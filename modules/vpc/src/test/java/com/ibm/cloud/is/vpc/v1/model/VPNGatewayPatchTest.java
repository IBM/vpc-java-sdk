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

import com.ibm.cloud.is.vpc.v1.model.VPNGatewayPatch;
import com.ibm.cloud.is.vpc.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the VPNGatewayPatch model.
 */
public class VPNGatewayPatchTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testVPNGatewayPatch() throws Throwable {
    VPNGatewayPatch vpnGatewayPatchModel = new VPNGatewayPatch.Builder()
      .availabilityMode("regional")
      .localAsn(Long.valueOf("64520"))
      .name("my-vpn-gateway")
      .build();
    assertEquals(vpnGatewayPatchModel.availabilityMode(), "regional");
    assertEquals(vpnGatewayPatchModel.localAsn(), Long.valueOf("64520"));
    assertEquals(vpnGatewayPatchModel.name(), "my-vpn-gateway");

    String json = TestUtilities.serialize(vpnGatewayPatchModel);

    VPNGatewayPatch vpnGatewayPatchModelNew = TestUtilities.deserialize(json, VPNGatewayPatch.class);
    assertTrue(vpnGatewayPatchModelNew instanceof VPNGatewayPatch);
    assertEquals(vpnGatewayPatchModelNew.availabilityMode(), "regional");
    assertEquals(vpnGatewayPatchModelNew.localAsn(), Long.valueOf("64520"));
    assertEquals(vpnGatewayPatchModelNew.name(), "my-vpn-gateway");
  }
  @Test
  public void testVPNGatewayPatchAsPatch() throws Throwable {
    VPNGatewayPatch vpnGatewayPatchModel = new VPNGatewayPatch.Builder()
      .availabilityMode("regional")
      .localAsn(Long.valueOf("64520"))
      .name("my-vpn-gateway")
      .build();

    Map<String, Object> mergePatch = vpnGatewayPatchModel.asPatch();

    assertEquals(mergePatch.get("availability_mode"), "regional");
    assertTrue(mergePatch.containsKey("local_asn"));
    assertEquals(mergePatch.get("name"), "my-vpn-gateway");
  }

}