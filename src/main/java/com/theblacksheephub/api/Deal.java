// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;

/**
 * A record the API returns.
 *
 * @param outcome One of: open, won, lost.
 */
public record Deal(
        long id,
        String title,
        String description,
        String dealType,
        String status,
        Long contactId,
        Long pipelineId,
        Long stageId,
        String stageName,
        String outcome,
        long valueCents,
        LocalDate expectedCloseDate,
        String propertyAddress,
        String propertyCity,
        Long propertyStateId,
        String propertyZip,
        Long arvCents,
        Long askingPriceCents,
        Long repairEstimateCents,
        Long offerCashCents,
        Long buyPriceCents,
        Long resalePriceCents,
        Long closingCostsCents,
        String source,
        Long probability,
        String priority,
        LocalDate earnestMoneyDueDate,
        LocalDate optionEndDate,
        LocalDate inspectionDate,
        LocalDate titleCommitmentDueDate,
        LocalDate titleObjectionDueDate,
        LocalDate financingDueDate,
        LocalDate assignmentDueDate,
        LocalDate buyerEarnestMoneyDueDate,
        LocalDate aToBClosingDate,
        LocalDate bToCClosingDate,
        List<String> datesDone,
        boolean archived,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt) {}
