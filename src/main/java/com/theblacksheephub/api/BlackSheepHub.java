// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.time.Duration;

/** One agent's Hub. Make a key at theblacksheephub.com/developers. */
public final class BlackSheepHub {
    /** The live API. */
    public static final String BASE_URL = "https://theblacksheephub.com/api/developer/v1";

    public final AccountApi account;
    public final ContactsApi contacts;
    public final GroupsApi groups;
    public final MessagesApi messages;
    public final NotesApi notes;
    public final TasksApi tasks;
    public final RemindersApi reminders;
    public final PipelinesApi pipelines;
    public final DealsApi deals;
    public final AppointmentsApi appointments;
    public final CampaignsApi campaigns;
    public final ListsApi lists;
    public final HomesApi homes;
    public final ReportsApi reports;
    public final TransactionsApi transactions;
    public final EventsApi events;
    public final ClassesApi classes;
    public final WebhooksApi webhooks;

    public BlackSheepHub(String apiKey) {
        this(apiKey, BASE_URL, Duration.ofSeconds(30), 2);
    }

    public BlackSheepHub(String apiKey, String baseUrl, Duration timeout, int maxRetries) {
        Transport http = new Transport(apiKey, baseUrl, timeout, maxRetries);
        account = new AccountApi(http);
        contacts = new ContactsApi(http);
        groups = new GroupsApi(http);
        messages = new MessagesApi(http);
        notes = new NotesApi(http);
        tasks = new TasksApi(http);
        reminders = new RemindersApi(http);
        pipelines = new PipelinesApi(http);
        deals = new DealsApi(http);
        appointments = new AppointmentsApi(http);
        campaigns = new CampaignsApi(http);
        lists = new ListsApi(http);
        homes = new HomesApi(http);
        reports = new ReportsApi(http);
        transactions = new TransactionsApi(http);
        events = new EventsApi(http);
        classes = new ClassesApi(http);
        webhooks = new WebhooksApi(http);
    }
}
