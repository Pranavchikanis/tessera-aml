package com.tessera.service.impl;

import com.tessera.entity.SystemNotification;
import com.tessera.entity.SystemUser;
import com.tessera.repository.SystemNotificationRepository;
import com.tessera.repository.SystemUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final SystemNotificationRepository notificationRepository;
    private final SystemUserRepository userRepository;

    @Transactional(readOnly = true)
    public List<SystemNotification> getMyNotifications(String email) {
        Optional<SystemUser> user = userRepository.findByEmail(email);
        if (user.isEmpty()) {
            return Collections.emptyList();
        }
        return notificationRepository.findByUserIdOrderByCreatedAtDesc(user.get().getId());
    }

    @Transactional
    public boolean markAsRead(Long notificationId, String email) {
        Optional<SystemUser> user = userRepository.findByEmail(email);
        if (user.isEmpty()) {
            return false;
        }

        Optional<SystemNotification> notificationOpt = notificationRepository.findById(notificationId);
        if (notificationOpt.isPresent()) {
            SystemNotification notification = notificationOpt.get();
            // Verify ownership to prevent IDOR
            if (notification.getUserId().equals(user.get().getId())) {
                notification.setIsRead(true);
                notificationRepository.save(notification);
                return true;
            } else {
                throw new SecurityException("Not authorized to modify this notification");
            }
        }
        return false;
    }
}
