/*
 * (C) Copyright IBM Corp. 2020, 2026.
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this file except in compliance with
 * the License. You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software distributed under the License is distributed on
 * an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the License for the
 * specific language governing permissions and limitations under the License.
 */

package com.ibm.cloud.is.vpc.v1.model;

import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * The getVolumeSoftwareAttachment options.
 */
public class GetVolumeSoftwareAttachmentOptions extends GenericModel {

  protected String volumeId;
  protected String id;

  /**
   * Builder.
   */
  public static class Builder {
    private String volumeId;
    private String id;

    /**
     * Instantiates a new Builder from an existing GetVolumeSoftwareAttachmentOptions instance.
     *
     * @param getVolumeSoftwareAttachmentOptions the instance to initialize the Builder with
     */
    private Builder(GetVolumeSoftwareAttachmentOptions getVolumeSoftwareAttachmentOptions) {
      this.volumeId = getVolumeSoftwareAttachmentOptions.volumeId;
      this.id = getVolumeSoftwareAttachmentOptions.id;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Instantiates a new builder with required properties.
     *
     * @param volumeId the volumeId
     * @param id the id
     */
    public Builder(String volumeId, String id) {
      this.volumeId = volumeId;
      this.id = id;
    }

    /**
     * Builds a GetVolumeSoftwareAttachmentOptions.
     *
     * @return the new GetVolumeSoftwareAttachmentOptions instance
     */
    public GetVolumeSoftwareAttachmentOptions build() {
      return new GetVolumeSoftwareAttachmentOptions(this);
    }

    /**
     * Set the volumeId.
     *
     * @param volumeId the volumeId
     * @return the GetVolumeSoftwareAttachmentOptions builder
     */
    public Builder volumeId(String volumeId) {
      this.volumeId = volumeId;
      return this;
    }

    /**
     * Set the id.
     *
     * @param id the id
     * @return the GetVolumeSoftwareAttachmentOptions builder
     */
    public Builder id(String id) {
      this.id = id;
      return this;
    }
  }

  protected GetVolumeSoftwareAttachmentOptions() { }

  protected GetVolumeSoftwareAttachmentOptions(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.volumeId,
      "volumeId cannot be empty");
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.id,
      "id cannot be empty");
    volumeId = builder.volumeId;
    id = builder.id;
  }

  /**
   * New builder.
   *
   * @return a GetVolumeSoftwareAttachmentOptions builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the volumeId.
   *
   * The volume identifier.
   *
   * @return the volumeId
   */
  public String volumeId() {
    return volumeId;
  }

  /**
   * Gets the id.
   *
   * The volume software attachment identifier.
   *
   * @return the id
   */
  public String id() {
    return id;
  }
}

