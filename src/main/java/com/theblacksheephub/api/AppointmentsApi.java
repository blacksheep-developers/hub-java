// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.util.List;

/** The appointments part of the API. */
public final class AppointmentsApi {
    private final Transport http;

    AppointmentsApi(Transport http) {
        this.http = http;
    }

    /** List appointments. Needs `appointments:read`. */
    public AppointmentPage list() {
        return list(null);
    }

    /** List appointments. Needs `appointments:read`. */
    public AppointmentPage list(AppointmentsListQuery query) {
        return http.send("GET", "/appointments", query, null, null, AppointmentPage.class);
    }

    /** List appointments, page after page. Needs `appointments:read`. */
    public Iterable<Appointment> all() {
        return all(null);
    }

    /** List appointments, page after page. Needs `appointments:read`. */
    public Iterable<Appointment> all(AppointmentsListQuery query) {
        return http.pages("/appointments", query, AppointmentPage.class);
    }

    /** Book an appointment. Needs `appointments:write`. */
    public Appointment create(AppointmentCreate body) {
        return create(body, Transport.newKey());
    }

    /** Book an appointment. Needs `appointments:write`. */
    public Appointment create(AppointmentCreate body, String idempotencyKey) {
        return http.send("POST", "/appointments", null, body, idempotencyKey, Appointment.class);
    }

    /** Get an appointment. Needs `appointments:read`. */
    public Appointment get(long appointmentId) {
        return http.send("GET", "/appointments/" + appointmentId, null, null, null, Appointment.class);
    }

    /** Move an appointment to another time. Needs `appointments:write`. */
    public Appointment move(long appointmentId, AppointmentMove body) {
        return http.send("PATCH", "/appointments/" + appointmentId, null, body, null, Appointment.class);
    }

    /** Cancel an appointment. Needs `appointments:write`. */
    public Appointment cancel(long appointmentId) {
        return cancel(appointmentId, Transport.newKey());
    }

    /** Cancel an appointment. Needs `appointments:write`. */
    public Appointment cancel(long appointmentId, String idempotencyKey) {
        return http.send("POST", "/appointments/" + appointmentId + "/cancel", null, null, idempotencyKey, Appointment.class);
    }
}
