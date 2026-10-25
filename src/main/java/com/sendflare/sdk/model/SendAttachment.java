package com.sendflare.sdk.model;

/** Attachment content must be a Base64-encoded string without a data URL prefix. */
public class SendAttachment {
    private String filename;
    private String content;
    private String contentType;
    private String contentId;
    private String disposition;

    public SendAttachment() {}

    public SendAttachment(String filename, String content) {
        this.filename = filename;
        this.content = content;
    }

    public String getFilename() { return filename; }
    public void setFilename(String filename) { this.filename = filename; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getContentType() { return contentType; }
    public void setContentType(String contentType) { this.contentType = contentType; }

    public String getContentId() { return contentId; }
    public void setContentId(String contentId) { this.contentId = contentId; }

    public String getDisposition() { return disposition; }
    public void setDisposition(String disposition) { this.disposition = disposition; }
}
