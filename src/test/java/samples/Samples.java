package samples;

import com.theblacksheephub.api.BlackSheepHub;
import com.theblacksheephub.api.BuyLeads;
import com.theblacksheephub.api.Contact;
import com.theblacksheephub.api.ContactCreate;
import com.theblacksheephub.api.ContactUpdate;
import com.theblacksheephub.api.ContactsListQuery;
import com.theblacksheephub.api.HubException;
import com.theblacksheephub.api.Purchase;
import com.theblacksheephub.api.TaskCreate;
import com.theblacksheephub.api.WebhookEvent;
import java.time.LocalDate;

/** The code shown in the README and at theblacksheephub.com/developers/docs. Tested with the rest. */
public final class Samples {
    private Samples() {}

    public static BlackSheepHub connect() {
        // sample: connect
        BlackSheepHub hub = new BlackSheepHub(System.getenv("HUB_API_KEY"));
        // sample end
        return hub;
    }

    public static void read(BlackSheepHub hub) {
        // sample: read
        for (Contact contact : hub.contacts.all(new ContactsListQuery().q("Garcia"))) {
            System.out.println(contact.firstName() + " " + contact.phone());
        }
        // sample end
    }

    public static void write(BlackSheepHub hub) {
        // sample: write
        Contact contact = hub.contacts.create(new ContactCreate().firstName("Ana").email("ana@example.com"));
        hub.tasks.create(new TaskCreate().title("Call Ana").contactId(contact.id()).dueDate(LocalDate.of(2027, 3, 4)));
        hub.contacts.update(contact.id(), new ContactUpdate().city("Waco").phone(null)); // null empties a value
        // sample end
    }

    public static void errors(BlackSheepHub hub) {
        // sample: errors
        try {
            hub.contacts.get(404);
        } catch (HubException error) {
            System.out.println(error.status() + " " + error.code() + " " + error.getMessage() + " " + error.requestId());
        }
        // sample end
    }

    public static void buy(BlackSheepHub hub) {
        // sample: buy
        String key = "order-1042"; // your own order number: send it again if you retry
        Purchase order = hub.lists.buy(7, new BuyLeads().maxLeads(10L), key);
        System.out.println(order.bought() + " " + order.costCents());
        // sample end
    }

    public static void webhook(byte[] body, String signature, String secret) {
        // sample: webhook
        // body: the raw request body. signature: the Hub-Signature header.
        WebhookEvent event = WebhookEvent.verify(body, signature, secret);
        System.out.println(event.type() + " " + event.data().id());
        // sample end
    }
}
