package com.example.ChatServerSpringWebsocket.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SendMessageRequestDTO {
  private String content;
  private String sender;
  private String roomId;
}
