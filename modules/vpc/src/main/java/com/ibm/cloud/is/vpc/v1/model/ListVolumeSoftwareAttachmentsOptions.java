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
 * The listVolumeSoftwareAttachments options.
 */
public class ListVolumeSoftwareAttachmentsOptions extends GenericModel {

  protected String volumeId;

  /**
   * Builder.
   */
  public static class Builder {
    private String volumeId;

    /**
     * Instantiates a new Builder from an existing ListVolumeSoftwareAttachmentsOptions instance.
     *
     * @param listVolumeSoftwareAttachmentsOptions the instance to initialize the Builder with
     */
    private Builder(ListVolumeSoftwareAttachmentsOptions listVolumeSoftwareAttachmentsOptions) {
      this.volumeId = listVolumeSoftwareAttachmentsOptions.volumeId;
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
     */
    public Builder(String volumeId) {
      this.volumeId = volumeId;
    }

    /**
     * Builds a ListVolumeSoftwareAttachmentsOptions.
     *
     * @return the new ListVolumeSoftwareAttachmentsOptions instance
     */
    public ListVolumeSoftwareAttachmentsOptions build() {
      return new ListVolumeSoftwareAttachmentsOptions(this);
    }

    /**
     * Set the volumeId.
     *
     * @param volumeId the volumeId
     * @return the ListVolumeSoftwareAttachmentsOptions builder
     */
    public Builder volumeId(String volumeId) {
      this.volumeId = volumeId;
      return this;
    }
  }

  protected ListVolumeSoftwareAttachmentsOptions() { }

  protected ListVolumeSoftwareAttachmentsOptions(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.volumeId,
      "volumeId cannot be empty");
    volumeId = builder.volumeId;
  }

  /**
   * New builder.
   *
   * @return a ListVolumeSoftwareAttachmentsOptions builder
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
}

