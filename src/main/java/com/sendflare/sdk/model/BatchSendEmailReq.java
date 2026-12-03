package com.sendflare.sdk.model;

import java.util.List;
import java.util.ArrayList;

/**
 * Batch Send Email request entity
 */
public class BatchSendEmailReq {
    private String from;
    private List<String> to;
    private String subject;
    private String body;
    private String text;
    private List<String> cc;
    private List<String> bcc;
    private List<String> replyTo;
    private List<SendAttachment> attachments;

    public BatchSendEmailReq() {
    }

    public BatchSendEmailReq(String from, List<String> to, String subject, String body, List<String> cc, List<String> bcc, List<String> replyTo) {
        this.from = from;
        this.to = to;
        this.subject = subject;
        this.body = body;
        this.cc = cc;
        this.bcc = bcc;
        this.replyTo = replyTo;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    /** The plain text version of the message. */
    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public List<String> getCC() {
        return cc;
    }

    public void setCC(List<String> cc) {
        this.cc = cc;
    }

    public List<String> getBCC() {
        return bcc;
    }

    public void setBCC(List<String> bcc) {
        this.bcc = bcc;
    }
    public List<SendAttachment> getAttachments() {
        return attachments;
    }

    public void setAttachments(List<SendAttachment> attachments) {
        this.attachments = attachments;
    }
}

