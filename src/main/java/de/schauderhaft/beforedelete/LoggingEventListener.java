package de.schauderhaft.beforedelete;

import org.springframework.data.relational.core.mapping.event.AbstractRelationalEventListener;
import org.springframework.data.relational.core.mapping.event.BeforeDeleteEvent;
import org.springframework.data.relational.core.mapping.event.BeforeSaveEvent;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class LoggingEventListener extends AbstractRelationalEventListener<User> {

	List<String> log = new ArrayList<>();

	@Override
	protected void onBeforeSave(BeforeSaveEvent event) {
		log.add("save: " + event.toString());
	}

	@Override
	protected void onBeforeDelete(BeforeDeleteEvent event) {
		log.add("delete: " + event.toString());
	}
}
