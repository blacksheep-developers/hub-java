// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.time.LocalDate;

/** Values to send. */
public final class DealCreate extends Body {
    public DealCreate description(String description) {
        put("description", description);
        return this;
    }

    public DealCreate dealType(String dealType) {
        put("deal_type", dealType);
        return this;
    }

    public DealCreate contactId(Long contactId) {
        put("contact_id", contactId);
        return this;
    }

    /** Leave out for the agent's default */
    public DealCreate pipelineId(Long pipelineId) {
        put("pipeline_id", pipelineId);
        return this;
    }

    /** Leave out for the first stage */
    public DealCreate stageId(Long stageId) {
        put("stage_id", stageId);
        return this;
    }

    public DealCreate expectedCloseDate(LocalDate expectedCloseDate) {
        put("expected_close_date", expectedCloseDate == null ? null : expectedCloseDate.toString());
        return this;
    }

    public DealCreate propertyAddress(String propertyAddress) {
        put("property_address", propertyAddress);
        return this;
    }

    public DealCreate propertyCity(String propertyCity) {
        put("property_city", propertyCity);
        return this;
    }

    /** Texas is 51 */
    public DealCreate propertyStateId(Long propertyStateId) {
        put("property_state_id", propertyStateId);
        return this;
    }

    public DealCreate propertyZip(String propertyZip) {
        put("property_zip", propertyZip);
        return this;
    }

    public DealCreate arvCents(Long arvCents) {
        put("arv_cents", arvCents);
        return this;
    }

    public DealCreate askingPriceCents(Long askingPriceCents) {
        put("asking_price_cents", askingPriceCents);
        return this;
    }

    public DealCreate repairEstimateCents(Long repairEstimateCents) {
        put("repair_estimate_cents", repairEstimateCents);
        return this;
    }

    public DealCreate offerCashCents(Long offerCashCents) {
        put("offer_cash_cents", offerCashCents);
        return this;
    }

    public DealCreate source(String source) {
        put("source", source);
        return this;
    }

    public DealCreate probability(Long probability) {
        put("probability", probability);
        return this;
    }

    /** One of: low, medium, high, urgent. */
    public DealCreate priority(String priority) {
        put("priority", priority);
        return this;
    }

    public DealCreate title(String title) {
        put("title", title);
        return this;
    }

    public DealCreate valueCents(Long valueCents) {
        put("value_cents", valueCents);
        return this;
    }
}
