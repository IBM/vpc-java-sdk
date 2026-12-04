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

import java.util.Date;

import com.google.gson.annotations.SerializedName;
import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * SnapshotSoftwareAttachment.
 */
public class SnapshotSoftwareAttachment extends GenericModel {

  /**
   * The resource type.
   */
  public interface ResourceType {
    /** snapshot_software_attachment. */
    String SNAPSHOT_SOFTWARE_ATTACHMENT = "snapshot_software_attachment";
  }

  @SerializedName("catalog_offering")
  protected SnapshotSoftwareAttachmentCatalogOffering catalogOffering;
  @SerializedName("created_at")
  protected Date createdAt;
  protected SnapshotSoftwareAttachmentEntitlement entitlement;
  protected String href;
  protected String id;
  protected String name;
  @SerializedName("resource_type")
  protected String resourceType;

  protected SnapshotSoftwareAttachment() { }

  /**
   * Gets the catalogOffering.
   *
   * The [catalog](https://cloud.ibm.com/docs/account?topic=account-restrict-by-user)
   * offering for this snapshot software attachment. May be absent if
   * `software_attachment.lifecycle_state` is not `stable`.
   *
   * @return the catalogOffering
   */
  public SnapshotSoftwareAttachmentCatalogOffering getCatalogOffering() {
    return catalogOffering;
  }

  /**
   * Gets the createdAt.
   *
   * The date and time that the snapshot software attachment was created.
   *
   * @return the createdAt
   */
  public Date getCreatedAt() {
    return createdAt;
  }

  /**
   * Gets the entitlement.
   *
   * The entitlement for the snapshot software attachment's licensable software.
   *
   * @return the entitlement
   */
  public SnapshotSoftwareAttachmentEntitlement getEntitlement() {
    return entitlement;
  }

  /**
   * Gets the href.
   *
   * The URL for this snapshot software attachment.
   *
   * @return the href
   */
  public String getHref() {
    return href;
  }

  /**
   * Gets the id.
   *
   * The unique identifier for this snapshot software attachment.
   *
   * @return the id
   */
  public String getId() {
    return id;
  }

  /**
   * Gets the name.
   *
   * The name for this snapshot software attachment. The name is unique across all software attachments for the
   * snapshot.
   *
   * @return the name
   */
  public String getName() {
    return name;
  }

  /**
   * Gets the resourceType.
   *
   * The resource type.
   *
   * @return the resourceType
   */
  public String getResourceType() {
    return resourceType;
  }
}

