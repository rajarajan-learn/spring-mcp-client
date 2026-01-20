package dev.thinktank.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatClientConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder builder,
                                 ObjectProvider<SyncMcpToolCallbackProvider> mcpTools) {
        SyncMcpToolCallbackProvider provider = mcpTools.getIfAvailable();
        if (provider != null) {
            builder.defaultToolCallbacks(provider);
        }
        return builder.build();
    }
}
