// Made by sdks/generate.py from the API description. Change that, not this.
package samples;

import com.theblacksheephub.api.*;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;

public final class Examples {
    private Examples() {}

    public static void run(BlackSheepHub hub) {
        {
            // all reads every page. list reads one.
            for (var contact : hub.contacts.all()) {
                System.out.println(contact.id() + " " + contact.firstName());
            }
        }
        {
            var contact = hub.contacts.create(new ContactCreate()
                .firstName("Ana")
                .lastName("Garcia")
                .email("ana@example.com"));
            System.out.println(contact.id() + " " + contact.firstName());
        }
        {
            var contact = hub.contacts.get(4021);
            System.out.println(contact.id() + " " + contact.firstName());
        }
        {
            var contact = hub.contacts.update(4021, new ContactUpdate().lastName("Garcia"));
            System.out.println(contact.id() + " " + contact.firstName());
        }
        {
            hub.contacts.delete(4021);
        }
        {
            var contact = hub.contacts.merge(4021, new ContactMerge().duplicateId(4022L));
            System.out.println(contact.id() + " " + contact.firstName());
        }
        {
            for (var group : hub.groups.list().data()) {
                System.out.println(group.id() + " " + group.name());
            }
        }
        {
            var group = hub.groups.create(new GroupCreate()
                .name("Spring sellers")
                .description("Ask about the roof"));
            System.out.println(group.id() + " " + group.name());
        }
        {
            var group = hub.groups.get(7);
            System.out.println(group.id() + " " + group.name());
        }
        {
            hub.groups.delete(7);
        }
        {
            var group = hub.groups.addContacts(7, new GroupAdd().contactIds(List.of(4021L)));
            System.out.println(group.id() + " " + group.name());
        }
        {
            hub.groups.removeContact(7, 4021);
        }
        {
            for (var note : hub.notes.list(4021).data()) {
                System.out.println(note.id() + " " + note.text());
            }
        }
        {
            var note = hub.notes.create(4021, new NoteCreate().text("Left a voicemail").pinned(false));
            System.out.println(note.id() + " " + note.text());
        }
        {
            // all reads every page. list reads one.
            for (var message : hub.messages.all(4021)) {
                System.out.println(message.id() + " " + message.text());
            }
        }
        {
            var message = hub.messages.send(4021, new MessageCreate()
                .channel("text")
                .text("Is Thursday at 2 still good?"), "order-1042");
            System.out.println(message.id() + " " + message.text());
        }
        {
            // all reads every page. list reads one.
            for (var task : hub.tasks.all()) {
                System.out.println(task.id() + " " + task.title());
            }
        }
        {
            var task = hub.tasks.create(new TaskCreate()
                .title("Call Ana")
                .description("Ask about the roof")
                .dueDate(LocalDate.parse("2027-03-04")));
            System.out.println(task.id() + " " + task.title());
        }
        {
            for (var person : hub.tasks.people().data()) {
                System.out.println(person.id() + " " + person.name());
            }
        }
        {
            var task = hub.tasks.get(7);
            System.out.println(task.id() + " " + task.title());
        }
        {
            var task = hub.tasks.update(7, new TaskUpdate().description("Ask about the roof"));
            System.out.println(task.id() + " " + task.title());
        }
        {
            hub.tasks.delete(7);
        }
        {
            // all reads every page. list reads one.
            for (var reminder : hub.reminders.all()) {
                System.out.println(reminder.id() + " " + reminder.title());
            }
        }
        {
            var reminder = hub.reminders.create(new ReminderCreate()
                .title("Call Ana")
                .remindAt(OffsetDateTime.parse("2027-03-04T14:30:00-06:00"))
                .description("Ask about the roof")
                .contactId(4021L));
            System.out.println(reminder.id() + " " + reminder.title());
        }
        {
            var reminder = hub.reminders.get(7);
            System.out.println(reminder.id() + " " + reminder.title());
        }
        {
            var reminder = hub.reminders.update(7, new ReminderUpdate().title("Call Ana"));
            System.out.println(reminder.id() + " " + reminder.title());
        }
        {
            hub.reminders.delete(7);
        }
        {
            for (var pipeline : hub.pipelines.list().data()) {
                System.out.println(pipeline.id() + " " + pipeline.name());
            }
        }
        {
            // all reads every page. list reads one.
            for (var deal : hub.deals.all()) {
                System.out.println(deal.id() + " " + deal.title());
            }
        }
        {
            var deal = hub.deals.create(new DealCreate()
                .title("100 Sample St")
                .description("Listing for Ana Garcia")
                .dealType("Listing"));
            System.out.println(deal.id() + " " + deal.title());
        }
        {
            var deal = hub.deals.get(7);
            System.out.println(deal.id() + " " + deal.title());
        }
        {
            var deal = hub.deals.update(7, new DealUpdate().description("Listing for Ana Garcia"));
            System.out.println(deal.id() + " " + deal.title());
        }
        {
            hub.deals.delete(7);
        }
        {
            // all reads every page. list reads one.
            for (var appointment : hub.appointments.all()) {
                System.out.println(appointment.id() + " " + appointment.status());
            }
        }
        {
            var appointment = hub.appointments.create(new AppointmentCreate()
                .contactId(4021L)
                .startsAt(OffsetDateTime.parse("2027-03-04T14:30:00-06:00"))
                .place("100 Sample St")
                .note("Bring the listing packet"));
            System.out.println(appointment.id() + " " + appointment.status());
        }
        {
            var appointment = hub.appointments.get(7);
            System.out.println(appointment.id() + " " + appointment.status());
        }
        {
            var appointment = hub.appointments.move(7, new AppointmentMove()
                .startsAt(OffsetDateTime.parse("2027-03-04T14:30:00-06:00")));
            System.out.println(appointment.id() + " " + appointment.status());
        }
        {
            var appointment = hub.appointments.cancel(7);
            System.out.println(appointment.id() + " " + appointment.status());
        }
        {
            for (var campaign : hub.campaigns.list().data()) {
                System.out.println(campaign.id() + " " + campaign.name());
            }
        }
        {
            // listContactsAll reads every page. listContacts reads one.
            for (var member : hub.campaigns.listContactsAll(7)) {
                System.out.println(member.contactId() + " " + member.status());
            }
        }
        {
            var member = hub.campaigns.addContact(7, new CampaignAdd().contactId(4021L));
            System.out.println(member.contactId() + " " + member.status());
        }
        {
            hub.campaigns.stopContact(7, 4021);
        }
        {
            for (var leadList : hub.lists.list().data()) {
                System.out.println(leadList.id() + " " + leadList.name());
            }
        }
        {
            // listContactsAll reads every page. listContacts reads one.
            for (var contact : hub.lists.listContactsAll(7)) {
                System.out.println(contact.id() + " " + contact.firstName());
            }
        }
        {
            var order = hub.lists.buy(7, new BuyLeads().maxLeads(10L), "order-1042");
            System.out.println(order.bought() + " " + order.costCents());
        }
        {
            var analysis = hub.homes.analyzeDeal(new DealQuestion()
                .address("100 Sample St, Austin, TX 78701")
                .priceCents(17000000L)
                .arvCents(41000000L));
            System.out.println(analysis.bestPlan() + " " + analysis.condition());
        }
        {
            var record = hub.homes.getPropertyRecord(new RecordQuestion()
                .address("100 Sample St, Austin, TX 78701")
                .zip("78701"));
            System.out.println(record.ownerName() + " " + record.yearBuilt());
        }
        {
            var me = hub.account.me();
            System.out.println(me.app() + " " + me.mode());
        }
        {
            var profile = hub.account.profile();
            System.out.println(profile.name() + " " + profile.email());
        }
        {
            // all reads every page. list reads one.
            for (var transaction : hub.transactions.all()) {
                System.out.println(transaction.id() + " " + transaction.status());
            }
        }
        {
            for (var hubEvent : hub.events.list().data()) {
                System.out.println(hubEvent.id() + " " + hubEvent.title());
            }
        }
        {
            for (var ceClass : hub.classes.list().data()) {
                System.out.println(ceClass.id() + " " + ceClass.name());
            }
        }
        {
            var report = hub.reports.kpis();
            System.out.println(report.fromMonth() + " " + report.toMonth());
        }
        {
            for (var row : hub.reports.marketing().data()) {
                System.out.println(row.name() + " " + row.profitCents());
            }
        }
        {
            // mailCampaignsAll reads every page. mailCampaigns reads one.
            for (var mailCampaign : hub.reports.mailCampaignsAll()) {
                System.out.println(mailCampaign.name() + " " + mailCampaign.responses());
            }
        }
        {
            var mailCampaign = hub.reports.mailCampaign(7);
            System.out.println(mailCampaign.name() + " " + mailCampaign.responses());
        }
        {
            for (var webhook : hub.webhooks.list().data()) {
                System.out.println(webhook.id() + " " + webhook.status());
            }
        }
        {
            var webhook = hub.webhooks.create(new WebhookCreate()
                .url("https://example.com/hub-webhook")
                .events(List.of("contact.created", "task.completed")));
            System.out.println(webhook.id() + " " + webhook.secret());
        }
        {
            hub.webhooks.delete(7);
        }
        {
            var webhook = hub.webhooks.enable(7);
            System.out.println(webhook.id() + " " + webhook.status());
        }
        {
            var ping = hub.webhooks.test(7);
            System.out.println(ping.eventId());
        }
        {
            // deliveriesAll reads every page. deliveries reads one.
            for (var delivery : hub.webhooks.deliveriesAll(7)) {
                System.out.println(delivery.event() + " " + delivery.status());
            }
        }
    }
}
