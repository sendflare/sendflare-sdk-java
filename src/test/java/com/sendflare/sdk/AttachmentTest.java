package com.sendflare.sdk;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.sendflare.sdk.model.*;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Base64;
import static org.junit.jupiter.api.Assertions.*;

class AttachmentTest {
    @Test
    void serializesSingleAndBatchAttachments() {
        Gson gson = new Gson();
        SendAttachment regular = new SendAttachment("文件.bin",
                Base64.getEncoder().encodeToString(new byte[]{0, (byte)255, 1, (byte)128}));
        SendAttachment inline = new SendAttachment("logo.png", "aGVsbG8=");
        inline.setContentType("image/png");
        inline.setContentId("logo");
        inline.setDisposition("inline");
        SendEmailReq single = new SendEmailReq();
        BatchSendEmailReq batch = new BatchSendEmailReq();
        assertFalse(gson.toJsonTree(single).getAsJsonObject().has("attachments"));
        assertFalse(gson.toJsonTree(batch).getAsJsonObject().has("attachments"));
        single.setAttachments(Arrays.asList(regular, inline));
        batch.setAttachments(Arrays.asList(regular, inline));
        for (Object req : new Object[]{single, batch}) {
            JsonObject payload = gson.toJsonTree(req).getAsJsonObject();
            assertEquals(2, payload.getAsJsonArray("attachments").size());
            JsonObject file = payload.getAsJsonArray("attachments").get(0).getAsJsonObject();
            assertEquals("AP8BgA==", file.get("content").getAsString());
            assertEquals("文件.bin", file.get("filename").getAsString());
            assertFalse(file.has("contentType"));
            assertFalse(file.has("contentId"));
            assertFalse(file.has("disposition"));
            JsonObject image = payload.getAsJsonArray("attachments").get(1).getAsJsonObject();
            assertEquals("image/png", image.get("contentType").getAsString());
            assertEquals("logo", image.get("contentId").getAsString());
            assertEquals("inline", image.get("disposition").getAsString());
        }
    }
}
