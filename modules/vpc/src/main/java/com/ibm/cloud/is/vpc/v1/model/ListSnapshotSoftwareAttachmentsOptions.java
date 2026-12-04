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
 * The listSnapshotSoftwareAttachments options.
 */
public class ListSnapshotSoftwareAttachmentsOptions extends GenericModel {

  protected String snapshotId;

  /**
   * Builder.
   */
  public static class Builder {
    private String snapshotId;

    /**
     * Instantiates a new Builder from an existing ListSnapshotSoftwareAttachmentsOptions instance.
     *
     * @param listSnapshotSoftwareAttachmentsOptions the instance to initialize the Builder with
     */
    private Builder(ListSnapshotSoftwareAttachmentsOptions listSnapshotSoftwareAttachmentsOptions) {
      this.snapshotId = listSnapshotSoftwareAttachmentsOptions.snapshotId;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Instantiates a new builder with required properties.
     *
     * @param snapshotId the snapshotId
     */
    public Builder(String snapshotId) {
      this.snapshotId = snapshotId;
    }

    /**
     * Builds a ListSnapshotSoftwareAttachmentsOptions.
     *
     * @return the new ListSnapshotSoftwareAttachmentsOptions instance
     */
    public ListSnapshotSoftwareAttachmentsOptions build() {
      return new ListSnapshotSoftwareAttachmentsOptions(this);
    }

    /**
     * Set the snapshotId.
     *
     * @param snapshotId the snapshotId
     * @return the ListSnapshotSoftwareAttachmentsOptions builder
     */
    public Builder snapshotId(String snapshotId) {
      this.snapshotId = snapshotId;
      return this;
    }
  }

  protected ListSnapshotSoftwareAttachmentsOptions() { }

  protected ListSnapshotSoftwareAttachmentsOptions(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.snapshotId,
      "snapshotId cannot be empty");
    snapshotId = builder.snapshotId;
  }

  /**
   * New builder.
   *
   * @return a ListSnapshotSoftwareAttachmentsOptions builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the snapshotId.
   *
   * The snapshot identifier.
   *
   * @return the snapshotId
   */
  public String snapshotId() {
    return snapshotId;
  }
}

