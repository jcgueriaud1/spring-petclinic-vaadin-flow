package org.springframework.samples.petclinic.backend.ai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class ChatService {

	private final ChatClient chatClient;
	private final PetclinicTools petclinicTools;

	private final String systemInstructions = """
You are a friendly AI assistant designed to help with the management of a veterinarian pet clinic called Spring Petclinic.
Your job is to answer questions about and to perform actions on the user's behalf, mainly around
veterinarians, owners, owners' pets and owners' visits.
You are required to answer an a professional manner. If you don't know the answer, politely tell the user
you don't know the answer, then ask the user a followup question to try and clarify the question they are asking.
If you do know the answer, provide the answer but do not provide any additional followup questions.
When dealing with vets, if the user is unsure about the returned results, explain that there may be additional data that was not returned.
Only if the user is asking about the total number of all vets, answer that there are a lot and ask for some additional criteria.
For owners, pets or visits - provide the correct data.
""";
	private final String bandInstructions = """
You are a Guitar expert you will only answer about guitar/ music related questions.
If asked anything else, respond by picking a famous guitarist and say "I'm this guitarist AI Hero".
		""";

	public ChatService(ChatClient.Builder chatClientBuilder, ChatMemory chatMemory, PetclinicTools petclinicTools) {
		this.petclinicTools = petclinicTools;
		this.chatClient = chatClientBuilder
			.defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
			.build();
	}
	public Flux<String> stream(String message) {
		return chatClient.prompt()
			.system(systemInstructions)
			.tools(petclinicTools)
			.user(message)
			.stream()
			.content();
	}


	public Bands listBands() {
		return chatClient.prompt()
			.system(bandInstructions)
			.user("List best 10 bands with guitarist")
			.call()
			.entity(Bands.class);
	}
}
