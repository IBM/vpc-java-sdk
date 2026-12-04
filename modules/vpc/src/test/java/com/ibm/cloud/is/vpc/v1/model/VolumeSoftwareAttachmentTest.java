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

import com.ibm.cloud.is.vpc.v1.model.CatalogOfferingVersionPlanReference;
import com.ibm.cloud.is.vpc.v1.model.CatalogOfferingVersionReference;
import com.ibm.cloud.is.vpc.v1.model.Deleted;
import com.ibm.cloud.is.vpc.v1.model.VolumeSoftwareAttachment;
import com.ibm.cloud.is.vpc.v1.model.VolumeSoftwareAttachmentCatalogOffering;
import com.ibm.cloud.is.vpc.v1.model.VolumeSoftwareAttachmentEntitlement;
import com.ibm.cloud.is.vpc.v1.model.VolumeSoftwareAttachmentEntitlementLicensableSoftware;
import com.ibm.cloud.is.vpc.v1.model.VolumeSoftwareAttachmentEntitlementLicensableSoftwareVendor;
import com.ibm.cloud.is.vpc.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the VolumeSoftwareAttachment model.
 */
public class VolumeSoftwareAttachmentTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testVolumeSoftwareAttachment() throws Throwable {
    VolumeSoftwareAttachment volumeSoftwareAttachmentModel = new VolumeSoftwareAttachment();
    assertNull(volumeSoftwareAttachmentModel.getCatalogOffering());
    assertNull(volumeSoftwareAttachmentModel.getCreatedAt());
    assertNull(volumeSoftwareAttachmentModel.getEntitlement());
    assertNull(volumeSoftwareAttachmentModel.getHref());
    assertNull(volumeSoftwareAttachmentModel.getId());
    assertNull(volumeSoftwareAttachmentModel.getName());
    assertNull(volumeSoftwareAttachmentModel.getResourceType());
  }
}