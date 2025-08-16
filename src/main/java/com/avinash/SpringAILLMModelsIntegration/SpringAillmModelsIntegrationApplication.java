package com.avinash.SpringAILLMModelsIntegration;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class SpringAillmModelsIntegrationApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringAillmModelsIntegrationApplication.class, args);
	}


	@RestController
	class OllamaLLMModelController{

		private ChatClient chatClient;
		public OllamaLLMModelController(OllamaChatModel ollamaChatModel){
			this.chatClient = ChatClient.builder(ollamaChatModel).build();
		}
		@GetMapping("/api/ollama/{message}")
		public ResponseEntity<String> getOllamaLLMResponse(@PathVariable("message") String query){
			System.out.println(chatClient.prompt(query).call().chatResponse().getMetadata());
			return ResponseEntity.ok(chatClient.prompt(query).call().content()) ;
		}
	}

}
