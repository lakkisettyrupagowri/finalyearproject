package com.example.hybridimageencryption.service;

import com.example.hybridimageencryption.dto.RequestView;
import com.example.hybridimageencryption.entity.Image;
import com.example.hybridimageencryption.entity.ImageRequest;
import com.example.hybridimageencryption.entity.User;
import com.example.hybridimageencryption.repository.ImageRepository;
import com.example.hybridimageencryption.repository.ImageRequestRepository;
import com.example.hybridimageencryption.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Image access-request workflow.
 *
 * <p>Replaces the JDBC logic of {@code SendRequestServlet} and
 * {@code ApproveRequestServlet}, plus the request queries embedded in
 * {@code request_status.jsp}, {@code incoming_requests.jsp},
 * {@code admin_view_requests.jsp} and {@code manage_requests.jsp}.</p>
 */
@Service
public class RequestService {

    private final ImageRequestRepository requestRepository;
    private final ImageRepository imageRepository;
    private final UserRepository userRepository;

    public RequestService(ImageRequestRepository requestRepository,
                          ImageRepository imageRepository,
                          UserRepository userRepository) {
        this.requestRepository = requestRepository;
        this.imageRepository = imageRepository;
        this.userRepository = userRepository;
    }

    /**
     * Original SendRequestServlet logic.
     *
     * @return {@code "already"} when a duplicate exists, {@code "sent"} on success,
     *         {@code "failed"} on error.
     */
    @Transactional
    public String sendRequest(Integer imageId, Integer ownerId, Integer requesterId) {

        try {
            if (requestRepository.existsByImageIdAndRequesterId(imageId, requesterId)) {
                return "already";
            }

            ImageRequest request = new ImageRequest();
            request.setImageId(imageId);
            request.setOwnerId(ownerId);
            request.setRequesterId(requesterId);
            request.setRequestStatus("PENDING");
            // Documented correction: the original insert left request_date NULL. The column
            // is displayed on the status pages and existing rows are populated, so the date
            // is now set consistently.
            request.setRequestDate(new Date());

            requestRepository.save(request);
            return "sent";
        } catch (Exception e) {
            return "failed";
        }
    }

    /** Original ApproveRequestServlet:
     *  update image_requests set request_status='APPROVED', response_date=now() where request_id=? */
    @Transactional
    public void approve(Integer requestId) {
        requestRepository.approve(requestId);
    }

    @Transactional(readOnly = true)
    public ImageRequest findById(Integer requestId) {
        return requestRepository.findById(requestId).orElse(null);
    }

    @Transactional(readOnly = true)
    public List<RequestView> findByRequester(Integer requesterId) {
        return toViews(requestRepository.findByRequesterIdOrderByRequestIdDesc(requesterId));
    }

    @Transactional(readOnly = true)
    public List<RequestView> findByOwner(Integer ownerId) {
        return toViews(requestRepository.findByOwnerIdOrderByRequestIdDesc(ownerId));
    }

    @Transactional(readOnly = true)
    public List<RequestView> findAllViews() {
        return toViews(requestRepository.findAllByOrderByRequestIdDesc());
    }

    @Transactional(readOnly = true)
    public long countByRequester(Integer requesterId) {
        return requestRepository.findByRequesterIdOrderByRequestIdDesc(requesterId).size();
    }

    @Transactional(readOnly = true)
    public long countApprovedByRequester(Integer requesterId) {
        return requestRepository
                .findByRequesterIdAndRequestStatus(requesterId, "APPROVED").size();
    }

    private List<RequestView> toViews(List<ImageRequest> requests) {

        Map<Integer, String> userNames = new HashMap<Integer, String>();
        for (User u : userRepository.findAll()) {
            userNames.put(u.getUserId(), u.getFullName());
        }

        Map<Integer, String> imageNames = new HashMap<Integer, String>();
        for (Image i : imageRepository.findAll()) {
            imageNames.put(i.getImageId(), i.getImageName());
        }

        List<RequestView> views = new ArrayList<RequestView>();
        for (ImageRequest r : requests) {
            RequestView v = new RequestView();
            v.setRequestId(r.getRequestId());
            v.setImageId(r.getImageId());
            v.setOwnerId(r.getOwnerId());
            v.setRequesterId(r.getRequesterId());
            v.setImageName(imageNames.get(r.getImageId()));
            v.setRequesterName(userNames.get(r.getRequesterId()));
            v.setOwnerName(userNames.get(r.getOwnerId()));
            v.setRequestStatus(r.getRequestStatus());
            v.setRequestDate(r.getRequestDate());
            v.setResponseDate(r.getResponseDate());
            views.add(v);
        }
        return views;
    }
}
