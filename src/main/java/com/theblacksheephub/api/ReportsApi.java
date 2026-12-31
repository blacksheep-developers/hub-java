// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.util.List;

/** The reports part of the API. */
public final class ReportsApi {
    private final Transport http;

    ReportsApi(Transport http) {
        this.http = http;
    }

    /** Read the KPI dashboard, month by month. Needs `reports:read`. */
    public KpiReport kpis() {
        return kpis(null);
    }

    /** Read the KPI dashboard, month by month. Needs `reports:read`. */
    public KpiReport kpis(ReportsKpisQuery query) {
        return http.send("GET", "/reports/kpis", query, null, null, KpiReport.class);
    }

    /** Read cost, leads, deals and profit by source, channel or campaign. Needs `reports:read`. */
    public MarketingReport marketing() {
        return marketing(null);
    }

    /** Read cost, leads, deals and profit by source, channel or campaign. Needs `reports:read`. */
    public MarketingReport marketing(ReportsMarketingQuery query) {
        return http.send("GET", "/reports/marketing", query, null, null, MarketingReport.class);
    }

    /** List mail campaigns and their results. Needs `reports:read`. */
    public MailCampaignPage mailCampaigns() {
        return mailCampaigns(null);
    }

    /** List mail campaigns and their results. Needs `reports:read`. */
    public MailCampaignPage mailCampaigns(ReportsMailCampaignsQuery query) {
        return http.send("GET", "/mail-campaigns", query, null, null, MailCampaignPage.class);
    }

    /** List mail campaigns and their results, page after page. Needs `reports:read`. */
    public Iterable<MailCampaign> mailCampaignsAll() {
        return mailCampaignsAll(null);
    }

    /** List mail campaigns and their results, page after page. Needs `reports:read`. */
    public Iterable<MailCampaign> mailCampaignsAll(ReportsMailCampaignsQuery query) {
        return http.pages("/mail-campaigns", query, MailCampaignPage.class);
    }

    /** Get one mail campaign, piece by piece. Needs `reports:read`. */
    public MailCampaignDetail mailCampaign(long campaignId) {
        return http.send("GET", "/mail-campaigns/" + campaignId, null, null, null, MailCampaignDetail.class);
    }
}
