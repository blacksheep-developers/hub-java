// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.time.LocalDate;
import java.util.List;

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

    /** Double closing: what the agent pays the seller */
    public DealCreate buyPriceCents(Long buyPriceCents) {
        put("buy_price_cents", buyPriceCents);
        return this;
    }

    /** Double closing: what the end buyer pays the agent */
    public DealCreate resalePriceCents(Long resalePriceCents) {
        put("resale_price_cents", resalePriceCents);
        return this;
    }

    /** Double closing: what both closings cost the agent */
    public DealCreate closingCostsCents(Long closingCostsCents) {
        put("closing_costs_cents", closingCostsCents);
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

    /** Earnest money and option fee */
    public DealCreate earnestMoneyDueDate(LocalDate earnestMoneyDueDate) {
        put("earnest_money_due_date", earnestMoneyDueDate == null ? null : earnestMoneyDueDate.toString());
        return this;
    }

    /** End of the option period */
    public DealCreate optionEndDate(LocalDate optionEndDate) {
        put("option_end_date", optionEndDate == null ? null : optionEndDate.toString());
        return this;
    }

    /** Inspection or walkthrough */
    public DealCreate inspectionDate(LocalDate inspectionDate) {
        put("inspection_date", inspectionDate == null ? null : inspectionDate.toString());
        return this;
    }

    /** Title commitment */
    public DealCreate titleCommitmentDueDate(LocalDate titleCommitmentDueDate) {
        put("title_commitment_due_date", titleCommitmentDueDate == null ? null : titleCommitmentDueDate.toString());
        return this;
    }

    /** Title objections */
    public DealCreate titleObjectionDueDate(LocalDate titleObjectionDueDate) {
        put("title_objection_due_date", titleObjectionDueDate == null ? null : titleObjectionDueDate.toString());
        return this;
    }

    /** Financing approval */
    public DealCreate financingDueDate(LocalDate financingDueDate) {
        put("financing_due_date", financingDueDate == null ? null : financingDueDate.toString());
        return this;
    }

    /** Assignment signed by */
    public DealCreate assignmentDueDate(LocalDate assignmentDueDate) {
        put("assignment_due_date", assignmentDueDate == null ? null : assignmentDueDate.toString());
        return this;
    }

    /** Your buyer's earnest money */
    public DealCreate buyerEarnestMoneyDueDate(LocalDate buyerEarnestMoneyDueDate) {
        put("buyer_earnest_money_due_date", buyerEarnestMoneyDueDate == null ? null : buyerEarnestMoneyDueDate.toString());
        return this;
    }

    /** Double closing: the agent buys from the seller */
    public DealCreate aToBClosingDate(LocalDate aToBClosingDate) {
        put("a_to_b_closing_date", aToBClosingDate == null ? null : aToBClosingDate.toString());
        return this;
    }

    /** Double closing: the agent resells to the end buyer */
    public DealCreate bToCClosingDate(LocalDate bToCClosingDate) {
        put("b_to_c_closing_date", bToCClosingDate == null ? null : bToCClosingDate.toString());
        return this;
    }

    /** The dates already met. Replaces the list */
    public DealCreate datesDone(List<String> datesDone) {
        put("dates_done", datesDone);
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
