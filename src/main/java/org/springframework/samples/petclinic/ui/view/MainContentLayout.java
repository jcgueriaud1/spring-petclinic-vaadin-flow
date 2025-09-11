package org.springframework.samples.petclinic.ui.view;

import java.time.Instant;
import java.util.Objects;
import com.vaadin.flow.component.HasElement;
import com.vaadin.flow.component.Unit;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.messages.MessageInput;
import com.vaadin.flow.component.messages.MessageList;
import com.vaadin.flow.component.messages.MessageListItem;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.Scroller;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.ParentLayout;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.router.RouterLayout;
import com.vaadin.flow.theme.lumo.LumoUtility;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.samples.petclinic.backend.ai.ChatService;
import org.springframework.samples.petclinic.ui.MainLayout;
import reactor.core.publisher.Flux;

@ParentLayout(MainLayout.class)
@Route
public class MainContentLayout extends VerticalLayout implements RouterLayout {

	private static final Logger log = LoggerFactory.getLogger(MainContentLayout.class);
	private final Div content = new Div();
	private final Dialog dialog;

	public MainContentLayout(ChatService chatService) {
		final HorizontalLayout footer = new HorizontalLayout(
				new Image("./images/vaadin.png", "Vaadin"),
				new Image("./images/spring-logo.svg", "Spring"));
		footer.addClassName("footer");

		setSizeFull();
		setJustifyContentMode(JustifyContentMode.BETWEEN);
		content.setSizeFull();

		dialog = new Dialog("Chat");

		// Live region for screen reader announcements
		Div liveRegion = new Div();
		liveRegion.getElement().setAttribute("aria-live", "polite");
		liveRegion.addClassName(LumoUtility.Accessibility.SCREEN_READER_ONLY);
		dialog.add(liveRegion);
		MessageList messageList = new MessageList();
		Scroller scroller = new Scroller(messageList);
		messageList.setMarkdown(true);
		MessageInput messageInput = new MessageInput();
		messageInput.setWidthFull();
		messageInput.addSubmitListener(e -> {

			String userInput = e.getValue();
			// Add the user message to the list
			messageList.addItem(createItem(userInput, false));

			// Add the Assistant message to the list
			MessageListItem newAssistantMessage = createItem("", true);
			messageList.addItem(newAssistantMessage);

			int messageListItemCount = messageList.getItems().size();
			chatService.stream(userInput).subscribe(token -> {
				getUI().get().access(() -> {
					newAssistantMessage.appendText(token);
					scroller.scrollToBottom();
				});
			}, error -> {
				log.error("error", error);
				// Handle error
			}, () -> {
				getUI().get().access(() -> {
					if (messageListItemCount != messageList.getItems().size()) {
						// Another message is still being processed
						return;
					}

					// Announce that a new message is available
					liveRegion.setText("New message available");
				});

			});
		});

		scroller.setHeight(70, Unit.VH);
		dialog.setWidth(50, Unit.VW);
		dialog.add(scroller);
		dialog.getFooter().add(messageInput);
		Button chatBox = new Button("Open Chat");
		chatBox.addClickListener(event -> {
			if (dialog.isOpened()) {
				dialog.close();
			} else {
				dialog.open();
			}
		});
		add(content, footer, chatBox,
			new Button("Bands", event -> {
				System.out.println(chatService.listBands());
			}));
	}


	private MessageListItem createItem(String text, boolean assistant) {
		MessageListItem item = new MessageListItem(text,
			assistant ? "Assistant" : "User");
		item.setUserColorIndex(assistant ? 2 : 1);
		return item;
	}


	@Override
	public void showRouterLayoutContent(HasElement hasElement) {
		Objects.requireNonNull(hasElement);
		Objects.requireNonNull(hasElement.getElement());
		content.removeAll();
		content.getElement().appendChild(hasElement.getElement());
	}

}
