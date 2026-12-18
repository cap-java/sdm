package com.sap.cds.sdm.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.InputStream;
import java.util.Map;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CmisDocument {
  private String attachmentId;
  private String objectId;
  private String fileName;
  private InputStream content;
  private String parentId;
  private String folderId;
  private String sourceFolderId;
  private String repositoryId;
  private String status;
  private String mimeType;
  private long contentLength;
  private String subdomain;
  private String url;
  private String contentId;
  private String type;
  private String uploadStatus;
  private String description;
  private Map<String, Object> secondaryProperties;
  private String upId;
}
