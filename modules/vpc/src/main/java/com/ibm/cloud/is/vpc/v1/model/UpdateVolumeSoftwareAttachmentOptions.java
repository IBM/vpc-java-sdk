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

import java.util.Map;

import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * The updateVolumeSoftwareAttachment options.
 */
public class UpdateVolumeSoftwareAttachmentOptions extends GenericModel {

  protected String volumeId;
  protected String id;
  protected Map<String, Object> volumeSoftwareAttachmentPatch;

  /**
   * Builder.
   */
  public static class Builder {
    private String volumeId;
    private String id;
    private Map<String, Object> volumeSoftwareAttachmentPatch;

    /**
     * Instantiates a new Builder from an existing UpdateVolumeSoftwareAttachmentOptions instance.
     *
     * @param updateVolumeSoftwareAttachmentOptions the instance to initialize the Builder with
     */
    private Builder(UpdateVolumeSoftwareAttachmentOptions updateVolumeSoftwareAttachmentOptions) {
      this.volumeId = updateVolumeSoftwareAttachmentOptions.volumeId;
      this.id = updateVolumeSoftwareAttachmentOptions.id;
      this.volumeSoftwareAttachmentPatch = updateVolumeSoftwareAttachmentOptions.volumeSoftwareAttachmentPatch;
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
     * @param volumeSoftwareAttachmentPatch the volumeSoftwareAttachmentPatch
     */
    public Builder(String volumeId, String id, Map<String, Object> volumeSoftwareAttachmentPatch) {
      this.volumeId = volumeId;
      this.id = id;
      this.volumeSoftwareAttachmentPatch = volumeSoftwareAttachmentPatch;
    }

    /**
     * Builds a UpdateVolumeSoftwareAttachmentOptions.
     *
     * @return the new UpdateVolumeSoftwareAttachmentOptions instance
     */
    public UpdateVolumeSoftwareAttachmentOptions build() {
      return new UpdateVolumeSoftwareAttachmentOptions(this);
    }

    /**
     * Set the volumeId.
     *
     * @param volumeId the volumeId
     * @return the UpdateVolumeSoftwareAttachmentOptions builder
     */
    public Builder volumeId(String volumeId) {
      this.volumeId = volumeId;
      return this;
    }

    /**
     * Set the id.
     *
     * @param id the id
     * @return the UpdateVolumeSoftwareAttachmentOptions builder
     */
    public Builder id(String id) {
      this.id = id;
      return this;
    }

    /**
     * Set the volumeSoftwareAttachmentPatch.
     *
     * @param volumeSoftwareAttachmentPatch the volumeSoftwareAttachmentPatch
     * @return the UpdateVolumeSoftwareAttachmentOptions builder
     */
    public Builder volumeSoftwareAttachmentPatch(Map<String, Object> volumeSoftwareAttachmentPatch) {
      this.volumeSoftwareAttachmentPatch = volumeSoftwareAttachmentPatch;
      return this;
    }
  }

  protected UpdateVolumeSoftwareAttachmentOptions() { }

  protected UpdateVolumeSoftwareAttachmentOptions(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.volumeId,
      "volumeId cannot be empty");
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.id,
      "id cannot be empty");
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.volumeSoftwareAttachmentPatch,
      "volumeSoftwareAttachmentPatch cannot be null");
    volumeId = builder.volumeId;
    id = builder.id;
    volumeSoftwareAttachmentPatch = builder.volumeSoftwareAttachmentPatch;
  }

  /**
   * New builder.
   *
   * @return a UpdateVolumeSoftwareAttachmentOptions builder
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

  /**
   * Gets the volumeSoftwareAttachmentPatch.
   *
   * The volume software attachment patch.
   *
   * @return the volumeSoftwareAttachmentPatch
   */
  public Map<String, Object> volumeSoftwareAttachmentPatch() {
    return volumeSoftwareAttachmentPatch;
  }
}

