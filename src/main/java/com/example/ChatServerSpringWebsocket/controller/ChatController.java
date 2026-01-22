package com.example.ChatServerSpringWebsocket.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import com.example.ChatServerSpringWebsocket.dto.SendMessageRequestDTO;
import com.example.ChatServerSpringWebsocket.dto.SendMessageResponseDTO;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Controller
@Slf4j
@RequiredArgsConstructor
public class ChatController {

  private final SimpMessagingTemplate simpMessagingTemplate;

  @MessageMapping("/messages/send")
  // @SendTo("/topic/messages")
  public void sendMessage(SendMessageRequestDTO requestDTO) {
    log.info("Received mmessge content: {}, sender: {}", requestDTO.getContent(), requestDTO.getSender());
    // return SendMessageResponseDTO.builder()
    // .content("Message received successfully from " + requestDTO.getSender() + ":
    // " + requestDTO.getContent())
    // .sender(requestDTO.getSender())
    // .build();
    SendMessageResponseDTO responseDTO = SendMessageResponseDTO.builder()
        .content("Message received successfully from " + requestDTO.getSender() + ": " + requestDTO.getContent())
        .sender(requestDTO.getSender())
        .build();

    simpMessagingTemplate.convertAndSend("/topic/messages/" + requestDTO.getRoomId(), responseDTO);

  }
}
