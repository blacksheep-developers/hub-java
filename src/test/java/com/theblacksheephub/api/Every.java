// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;

final class Every {
    private Every() {}

    static void call(BlackSheepHub hub) {
        OffsetDateTime at = OffsetDateTime.parse("2027-03-04T15:30:00-06:00");
        LocalDate day = LocalDate.parse("2027-03-04");
        hub.contacts.list(new ContactsListQuery().limit(7L).cursor("0").email("Zoë & Co").phone("Zoë & Co").q("Zoë & Co").updatedSince(at).groupId(7L));
        hub.contacts.all(new ContactsListQuery().limit(7L).email("Zoë & Co").phone("Zoë & Co").q("Zoë & Co").updatedSince(at).groupId(7L)).forEach(row -> {});
        hub.contacts.create(new ContactCreate().lastName("Zoë & Co").email("Zoë & Co").phone("Zoë & Co").phoneSecondary("Zoë & Co").company("Zoë & Co").jobTitle("Zoë & Co").address("Zoë & Co").city("Zoë & Co").state("Zoë & Co").zip("Zoë & Co").country("Zoë & Co").source("Zoë & Co").marketingChannel("Zoë & Co").marketingCampaign("Zoë & Co").notes("Zoë & Co").type("Zoë & Co").stage("prospect").tags(List.of("Zoë & Co")).doNotContact(true).textOptOut(true).emailOptOut(true).firstName("Zoë & Co"));
        hub.contacts.get(7);
        hub.contacts.update(7, new ContactUpdate().lastName("Zoë & Co").email("Zoë & Co").phone("Zoë & Co").phoneSecondary("Zoë & Co").company("Zoë & Co").jobTitle("Zoë & Co").address("Zoë & Co").city("Zoë & Co").state("Zoë & Co").zip("Zoë & Co").country("Zoë & Co").source("Zoë & Co").marketingChannel("Zoë & Co").marketingCampaign("Zoë & Co").notes("Zoë & Co").type("Zoë & Co").stage("prospect").tags(List.of("Zoë & Co")).doNotContact(true).textOptOut(true).emailOptOut(true).firstName("Zoë & Co").addTags(List.of("Zoë & Co")).removeTags(List.of("Zoë & Co")));
        hub.contacts.delete(7);
        hub.contacts.merge(7, new ContactMerge().duplicateId(7L));
        hub.groups.list();
        hub.groups.create(new GroupCreate().name("Zoë & Co").description("Zoë & Co"));
        hub.groups.get(7);
        hub.groups.delete(7);
        hub.groups.addContacts(7, new GroupAdd().contactIds(List.of(7L)));
        hub.groups.removeContact(7, 7);
        hub.notes.list(7);
        hub.notes.create(7, new NoteCreate().text("Zoë & Co").pinned(true));
        hub.messages.list(7, new MessagesListQuery().limit(7L).cursor("0"));
        hub.messages.all(7, new MessagesListQuery().limit(7L)).forEach(row -> {});
        hub.messages.send(7, new MessageCreate().channel("text").text("Zoë & Co").subject("Zoë & Co"));
        hub.tasks.list(new TasksListQuery().limit(7L).cursor("0").status("pending").contactId(7L).dueBefore(day));
        hub.tasks.all(new TasksListQuery().limit(7L).status("pending").contactId(7L).dueBefore(day)).forEach(row -> {});
        hub.tasks.create(new TaskCreate().description("Zoë & Co").dueDate(day).dueTime("Zoë & Co").priority("low").assignedTo(7L).title("Zoë & Co").contactId(7L));
        hub.tasks.people();
        hub.tasks.get(7);
        hub.tasks.update(7, new TaskUpdate().description("Zoë & Co").dueDate(day).dueTime("Zoë & Co").priority("low").assignedTo(7L).title("Zoë & Co").completed(true));
        hub.tasks.delete(7);
        hub.reminders.list(new RemindersListQuery().limit(7L).cursor("0").completed(true));
        hub.reminders.all(new RemindersListQuery().limit(7L).completed(true)).forEach(row -> {});
        hub.reminders.create(new ReminderCreate().title("Zoë & Co").remindAt(at).description("Zoë & Co").contactId(7L).repeats("one_time").email(true));
        hub.reminders.get(7);
        hub.reminders.update(7, new ReminderUpdate().title("Zoë & Co").remindAt(at).description("Zoë & Co").completed(true));
        hub.reminders.delete(7);
        hub.pipelines.list();
        hub.deals.list(new DealsListQuery().limit(7L).cursor("0").pipelineId(7L).contactId(7L).archived(true));
        hub.deals.all(new DealsListQuery().limit(7L).pipelineId(7L).contactId(7L).archived(true)).forEach(row -> {});
        hub.deals.create(new DealCreate().description("Zoë & Co").dealType("Zoë & Co").contactId(7L).pipelineId(7L).stageId(7L).expectedCloseDate(day).propertyAddress("Zoë & Co").propertyCity("Zoë & Co").propertyStateId(7L).propertyZip("Zoë & Co").arvCents(7L).askingPriceCents(7L).repairEstimateCents(7L).offerCashCents(7L).buyPriceCents(7L).resalePriceCents(7L).closingCostsCents(7L).source("Zoë & Co").probability(7L).priority("low").earnestMoneyDueDate(day).optionEndDate(day).inspectionDate(day).titleCommitmentDueDate(day).titleObjectionDueDate(day).financingDueDate(day).assignmentDueDate(day).buyerEarnestMoneyDueDate(day).aToBClosingDate(day).bToCClosingDate(day).datesDone(List.of("earnest_money_due_date")).title("Zoë & Co").valueCents(7L));
        hub.deals.get(7);
        hub.deals.update(7, new DealUpdate().description("Zoë & Co").dealType("Zoë & Co").contactId(7L).pipelineId(7L).stageId(7L).expectedCloseDate(day).propertyAddress("Zoë & Co").propertyCity("Zoë & Co").propertyStateId(7L).propertyZip("Zoë & Co").arvCents(7L).askingPriceCents(7L).repairEstimateCents(7L).offerCashCents(7L).buyPriceCents(7L).resalePriceCents(7L).closingCostsCents(7L).source("Zoë & Co").probability(7L).priority("low").earnestMoneyDueDate(day).optionEndDate(day).inspectionDate(day).titleCommitmentDueDate(day).titleObjectionDueDate(day).financingDueDate(day).assignmentDueDate(day).buyerEarnestMoneyDueDate(day).aToBClosingDate(day).bToCClosingDate(day).datesDone(List.of("earnest_money_due_date")).title("Zoë & Co").valueCents(7L));
        hub.deals.delete(7);
        hub.appointments.list(new AppointmentsListQuery().limit(7L).cursor("0").contactId(7L).status("set").startsAfter(at));
        hub.appointments.all(new AppointmentsListQuery().limit(7L).contactId(7L).status("set").startsAfter(at)).forEach(row -> {});
        hub.appointments.create(new AppointmentCreate().contactId(7L).startsAt(at).place("Zoë & Co").note("Zoë & Co").tellContact(true));
        hub.appointments.get(7);
        hub.appointments.move(7, new AppointmentMove().startsAt(at));
        hub.appointments.cancel(7);
        hub.campaigns.list();
        hub.campaigns.listContacts(7, new CampaignsListContactsQuery().limit(7L).cursor("0"));
        hub.campaigns.listContactsAll(7, new CampaignsListContactsQuery().limit(7L)).forEach(row -> {});
        hub.campaigns.addContact(7, new CampaignAdd().contactId(7L));
        hub.campaigns.stopContact(7, 7);
        hub.lists.list();
        hub.lists.listContacts(7, new ListsListContactsQuery().limit(7L).cursor("0"));
        hub.lists.listContactsAll(7, new ListsListContactsQuery().limit(7L)).forEach(row -> {});
        hub.lists.buy(7, new BuyLeads().maxLeads(7L));
        hub.homes.analyzeDeal(new DealQuestion().address("Zoë & Co").priceCents(7L).repairsCents(7L).arvCents(7L).asIsCents(7L).rentCents(7L).condition("A").beds(7L).baths(1.5).sqft(7L).yearBuilt(7L));
        hub.homes.getPropertyRecord(new RecordQuestion().address("Zoë & Co").zip("Zoë & Co"));
        hub.account.me();
        hub.account.profile();
        hub.transactions.list(new TransactionsListQuery().status("open").limit(7L).cursor("0"));
        hub.transactions.all(new TransactionsListQuery().status("open").limit(7L)).forEach(row -> {});
        hub.events.list();
        hub.classes.list();
        hub.reports.kpis(new ReportsKpisQuery().fromMonth("Zoë & Co").toMonth("Zoë & Co").source("Zoë & Co"));
        hub.reports.marketing(new ReportsMarketingQuery().by("source").period("30_days"));
        hub.reports.mailCampaigns(new ReportsMailCampaignsQuery().limit(7L).cursor("0").status("draft"));
        hub.reports.mailCampaignsAll(new ReportsMailCampaignsQuery().limit(7L).status("draft")).forEach(row -> {});
        hub.reports.mailCampaign(7);
        hub.webhooks.list();
        hub.webhooks.create(new WebhookCreate().url("Zoë & Co").events(List.of("Zoë & Co")));
        hub.webhooks.delete(7);
        hub.webhooks.enable(7);
        hub.webhooks.test(7);
        hub.webhooks.deliveries(7, new WebhooksDeliveriesQuery().limit(7L).cursor("0"));
        hub.webhooks.deliveriesAll(7, new WebhooksDeliveriesQuery().limit(7L)).forEach(row -> {});
    }
}
