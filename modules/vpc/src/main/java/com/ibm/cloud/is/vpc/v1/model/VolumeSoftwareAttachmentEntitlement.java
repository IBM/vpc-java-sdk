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

import java.util.List;

import com.google.gson.annotations.SerializedName;
import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * The entitlement for the volume software attachment's licensable software.
 */
public class VolumeSoftwareAttachmentEntitlement extends GenericModel {

  @SerializedName("licensable_software")
  protected List<VolumeSoftwareAttachmentEntitlementLicensableSoftware> licensableSoftware;

  protected VolumeSoftwareAttachmentEntitlement() { }

  /**
   * Gets the licensableSoftware.
   *
   * The licensable software for this volume software attachment entitlement. The software will be licensed when an
   * instance is provisioned from this volume.
   *
   * @return the licensableSoftware
   */
  public List<VolumeSoftwareAttachmentEntitlementLicensableSoftware> getLicensableSoftware() {
    return licensableSoftware;
  }
}

