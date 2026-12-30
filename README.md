# The Black Sheep Hub API for Java

Work with one StepStone agent's CRM: contacts, tasks, deals, appointments, campaigns and lead lists.

[Documentation](https://theblacksheephub.com/developers/docs) · [Get a key](https://theblacksheephub.com/developers)

## Install

```xml
<dependency>
  <groupId>com.theblacksheephub</groupId>
  <artifactId>hub</artifactId>
  <version>1.1.0</version>
</dependency>
```

Needs Java 17 or newer.

## Use it

```java
import com.theblacksheephub.api.*;

BlackSheepHub hub = new BlackSheepHub(System.getenv("HUB_API_KEY"));

for (Contact contact : hub.contacts.all(new ContactsListQuery().q("Garcia"))) {
    System.out.println(contact.firstName() + " " + contact.phone());
}
```

A `bsk_test_` key works with made-up data. A `bsk_live_` key works with the agent's real CRM, once the agent and StepStone have approved your app. Keep keys on your server, never in a web page or a phone app.

## Add and change

```java
Contact contact = hub.contacts.create(new ContactCreate().firstName("Ana").email("ana@example.com"));
hub.tasks.create(new TaskCreate().title("Call Ana").contactId(contact.id()).dueDate(LocalDate.of(2027, 3, 4)));
hub.contacts.update(contact.id(), new ContactUpdate().city("Waco").phone(null)); // null empties a value
```

## Errors

```java
try {
    hub.contacts.get(404);
} catch (HubException error) {
    System.out.println(error.status() + " " + error.code() + " " + error.getMessage() + " " + error.requestId());
}
```

Calls that are safe to repeat are tried up to two more times when the Hub is busy or cannot be reached.

## Buying leads

```java
String key = "order-1042"; // your own order number: send it again if you retry
Purchase order = hub.lists.buy(7, new BuyLeads().maxLeads(10L), key);
System.out.println(order.bought() + " " + order.costCents());
```

This spends the agent's money. The key makes sure one order is placed once, however many times you send it.

## Webhooks

```java
// body: the raw request body. signature: the Hub-Signature header.
WebhookEvent event = WebhookEvent.verify(body, signature, secret);
System.out.println(event.type() + " " + event.data().id());
```

An error here means the notice did not come from the Hub: answer 400 and ignore it.

## Changing this library

It is made from the API's own description, so changes made here are overwritten. Tell us about a problem in Issues. MIT license.
