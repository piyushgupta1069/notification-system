package com.notification.system.factory;

import com.notification.system.channel.NotificationChannel;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class NotificationFactory {

    private final Map<String, NotificationChannel> channelMap;

    public NotificationFactory(Map<String, NotificationChannel> channelMap) {
        this.channelMap = channelMap;
    }

    public NotificationChannel getChannel(String type) {
        NotificationChannel channel = channelMap.get(type.toUpperCase());
        if (channel == null) {
            throw new IllegalArgumentException("Unsupported notification type");
        }
        return channel;
    }
}
