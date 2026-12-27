// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.time.LocalDate;

/** Send only what changes. null empties a field. */
public final class DealUpdate extends Body {
    public DealUpdate description(String description) {
        put("description", description);
        return this;
    }

    public DealUpdate dealType(String dealType) {
        put("deal_type", dealType);
        return this;
    }

    public DealUpdate contactId(Long contactId) {
        put("contact_id", contactId);
        return this;
    }

    /** Leave out for the agent's default */
    public DealUpdate pipelineId(Long pipelineId) {
        put("pipeline_id", pipelineId);
        return this;
    }

    /** Leave out for the first stage */
    public DealUpdate stageId(Long stageId) {
        put("stage_id", stageId);
        return this;
    }

    public DealUpdate expectedCloseDate(LocalDate expectedCloseDate) {
        put("expected_close_date", expectedCloseDate == null ? null : expectedCloseDate.toString());
        return this;
    }

    public DealUpdate propertyAddress(String propertyAddress) {
        put("property_address", propertyAddress);
        return this;
    }

    public DealUpdate propertyCity(String propertyCity) {
        put("property_city", propertyCity);
        return this;
    }

    /** Texas is 51 */
    public DealUpdate propertyStateId(Long propertyStateId) {
        put("property_state_id", propertyStateId);
        return this;
    }

    public DealUpdate propertyZip(String propertyZip) {
        put("property_zip", propertyZip);
        return this;
    }

    public DealUpdate arvCents(Long arvCents) {
        put("arv_cents", arvCents);
        return this;
    }

    public DealUpdate askingPriceCents(Long askingPriceCents) {
        put("asking_price_cents", askingPriceCents);
        return this;
    }

    public DealUpdate repairEstimateCents(Long repairEstimateCents) {
        put("repair_estimate_cents", repairEstimateCents);
        return this;
    }

    public DealUpdate offerCashCents(Long offerCashCents) {
        put("offer_cash_cents", offerCashCents);
        return this;
    }

    public DealUpdate source(String source) {
        put("source", source);
        return this;
    }

    public DealUpdate probability(Long probability) {
        put("probability", probability);
        return this;
    }

    /** One of: low, medium, high, urgent. */
    public DealUpdate priority(String priority) {
        put("priority", priority);
        return this;
    }

    public DealUpdate title(String title) {
        put("title", title);
        return this;
    }

    public DealUpdate valueCents(Long valueCents) {
        put("value_cents", valueCents);
        return this;
    }
}
