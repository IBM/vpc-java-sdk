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

import com.ibm.cloud.is.vpc.v1.model.ResourceGroupIdentityById;
import com.ibm.cloud.is.vpc.v1.model.SubnetIdentityById;
import com.ibm.cloud.is.vpc.v1.model.VPNGatewayMemberPrivateIPPrototypeReservedIPPrototypeVPNGatewayContext;
import com.ibm.cloud.is.vpc.v1.model.VPNGatewayMemberPrototype;
import com.ibm.cloud.is.vpc.v1.model.VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeByMemberVPNGatewayZonalAvailabilityModeByMemberVPNGatewayPolicyModePrototype;
import com.ibm.cloud.is.vpc.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeByMemberVPNGatewayZonalAvailabilityModeByMemberVPNGatewayPolicyModePrototype model.
 */
public class VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeByMemberVPNGatewayZonalAvailabilityModeByMemberVPNGatewayPolicyModePrototypeTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testVPNGatewayPrototypeVPNGatewayZonalAvailabilityModeByMemberVPNGatewayZonalAvailabilityModeByMemberVPNGatewayPolicyModePrototype() throws Throwable {
    ResourceGroupIdentityById resourceGroupIdentityModel = new ResourceGroupIdentityById.Builder()
      .id("fee82deba12e4c0fb69c3b09d1f12345")
      .build();
    assertEquals(resourceGroupIdentityModel.id(), "fee82deba12e4c0fb69c3b09d1f12345");

    SubnetIdentityById subnetIdentityModel = new SubnetIdentityById.Builder()
      .id("0717-7ec86020-1c6e-4889-b3f0-a15f2e50f87e")
      .build();
    assertEquals(subnetIdentityModel.id(), "0717-7ec86020-1c6e-4889-b3f0-a15f2e50f87e");

    VPNGatewayMemberPrivateIPPrototypeReservedIPPrototypeVPNGatewayContext vpnGatewayMemberPrivateIpPrototypeModel = new VPNGatewayMemberPrivateIPPrototypeReservedIPPrototypeVPNGatewayContext.Builder()
      .subnet(subnetIdentityModel)
      .build();
    assertEquals(vpnGatewayMemberPrivateIpPrototypeModel.subnet(), subnetIdentityModel);

    VPNGatewayMemberPrototype vpnGatewayMemberPrototypeModel = new VPNGatewayMemberPrototype.Builder()
      .privateIp(vpnGatewayMemberPrivateIpPrototypeModel)
      .build();
    assertEquals(vpnGatewayMemberPrototypeModel.privateIp(), vpnGatewayMemberPrivateIpPrototypeModel);

    VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeByMemberVPNGatewayZonalAvailabilityModeByMemberVPNGatewayPolicyModePrototype vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeByMemberVpnGatewayZonalAvailabilityModeByMemberVpnGatewayPolicyModePrototypeModel = new VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeByMemberVPNGatewayZonalAvailabilityModeByMemberVPNGatewayPolicyModePrototype.Builder()
      .name("my-vpn-gateway")
      .resourceGroup(resourceGroupIdentityModel)
      .availabilityMode("zonal")
      .members(java.util.Arrays.asList(vpnGatewayMemberPrototypeModel))
      .mode("policy")
      .build();
    assertEquals(vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeByMemberVpnGatewayZonalAvailabilityModeByMemberVpnGatewayPolicyModePrototypeModel.name(), "my-vpn-gateway");
    assertEquals(vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeByMemberVpnGatewayZonalAvailabilityModeByMemberVpnGatewayPolicyModePrototypeModel.resourceGroup(), resourceGroupIdentityModel);
    assertEquals(vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeByMemberVpnGatewayZonalAvailabilityModeByMemberVpnGatewayPolicyModePrototypeModel.availabilityMode(), "zonal");
    assertEquals(vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeByMemberVpnGatewayZonalAvailabilityModeByMemberVpnGatewayPolicyModePrototypeModel.members(), java.util.Arrays.asList(vpnGatewayMemberPrototypeModel));
    assertEquals(vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeByMemberVpnGatewayZonalAvailabilityModeByMemberVpnGatewayPolicyModePrototypeModel.mode(), "policy");

    String json = TestUtilities.serialize(vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeByMemberVpnGatewayZonalAvailabilityModeByMemberVpnGatewayPolicyModePrototypeModel);

    VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeByMemberVPNGatewayZonalAvailabilityModeByMemberVPNGatewayPolicyModePrototype vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeByMemberVpnGatewayZonalAvailabilityModeByMemberVpnGatewayPolicyModePrototypeModelNew = TestUtilities.deserialize(json, VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeByMemberVPNGatewayZonalAvailabilityModeByMemberVPNGatewayPolicyModePrototype.class);
    assertTrue(vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeByMemberVpnGatewayZonalAvailabilityModeByMemberVpnGatewayPolicyModePrototypeModelNew instanceof VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeByMemberVPNGatewayZonalAvailabilityModeByMemberVPNGatewayPolicyModePrototype);
    assertEquals(vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeByMemberVpnGatewayZonalAvailabilityModeByMemberVpnGatewayPolicyModePrototypeModelNew.name(), "my-vpn-gateway");
    assertEquals(vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeByMemberVpnGatewayZonalAvailabilityModeByMemberVpnGatewayPolicyModePrototypeModelNew.resourceGroup().toString(), resourceGroupIdentityModel.toString());
    assertEquals(vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeByMemberVpnGatewayZonalAvailabilityModeByMemberVpnGatewayPolicyModePrototypeModelNew.availabilityMode(), "zonal");
    assertEquals(vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeByMemberVpnGatewayZonalAvailabilityModeByMemberVpnGatewayPolicyModePrototypeModelNew.mode(), "policy");
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testVPNGatewayPrototypeVPNGatewayZonalAvailabilityModeByMemberVPNGatewayZonalAvailabilityModeByMemberVPNGatewayPolicyModePrototypeError() throws Throwable {
    new VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeByMemberVPNGatewayZonalAvailabilityModeByMemberVPNGatewayPolicyModePrototype.Builder().build();
  }

}