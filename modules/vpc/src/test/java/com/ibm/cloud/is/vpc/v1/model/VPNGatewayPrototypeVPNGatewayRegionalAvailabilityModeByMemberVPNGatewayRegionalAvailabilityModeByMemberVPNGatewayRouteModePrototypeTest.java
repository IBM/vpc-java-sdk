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
import com.ibm.cloud.is.vpc.v1.model.VPNGatewayPrototypeVPNGatewayRegionalAvailabilityModeByMemberVPNGatewayRegionalAvailabilityModeByMemberVPNGatewayRouteModePrototype;
import com.ibm.cloud.is.vpc.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the VPNGatewayPrototypeVPNGatewayRegionalAvailabilityModeByMemberVPNGatewayRegionalAvailabilityModeByMemberVPNGatewayRouteModePrototype model.
 */
public class VPNGatewayPrototypeVPNGatewayRegionalAvailabilityModeByMemberVPNGatewayRegionalAvailabilityModeByMemberVPNGatewayRouteModePrototypeTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testVPNGatewayPrototypeVPNGatewayRegionalAvailabilityModeByMemberVPNGatewayRegionalAvailabilityModeByMemberVPNGatewayRouteModePrototype() throws Throwable {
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

    VPNGatewayPrototypeVPNGatewayRegionalAvailabilityModeByMemberVPNGatewayRegionalAvailabilityModeByMemberVPNGatewayRouteModePrototype vpnGatewayPrototypeVpnGatewayRegionalAvailabilityModeByMemberVpnGatewayRegionalAvailabilityModeByMemberVpnGatewayRouteModePrototypeModel = new VPNGatewayPrototypeVPNGatewayRegionalAvailabilityModeByMemberVPNGatewayRegionalAvailabilityModeByMemberVPNGatewayRouteModePrototype.Builder()
      .name("my-vpn-gateway")
      .resourceGroup(resourceGroupIdentityModel)
      .availabilityMode("regional")
      .members(java.util.Arrays.asList(vpnGatewayMemberPrototypeModel))
      .advertisedCidrs(java.util.Arrays.asList("192.168.3.0/24"))
      .localAsn(Long.valueOf("64520"))
      .mode("route")
      .build();
    assertEquals(vpnGatewayPrototypeVpnGatewayRegionalAvailabilityModeByMemberVpnGatewayRegionalAvailabilityModeByMemberVpnGatewayRouteModePrototypeModel.name(), "my-vpn-gateway");
    assertEquals(vpnGatewayPrototypeVpnGatewayRegionalAvailabilityModeByMemberVpnGatewayRegionalAvailabilityModeByMemberVpnGatewayRouteModePrototypeModel.resourceGroup(), resourceGroupIdentityModel);
    assertEquals(vpnGatewayPrototypeVpnGatewayRegionalAvailabilityModeByMemberVpnGatewayRegionalAvailabilityModeByMemberVpnGatewayRouteModePrototypeModel.availabilityMode(), "regional");
    assertEquals(vpnGatewayPrototypeVpnGatewayRegionalAvailabilityModeByMemberVpnGatewayRegionalAvailabilityModeByMemberVpnGatewayRouteModePrototypeModel.members(), java.util.Arrays.asList(vpnGatewayMemberPrototypeModel));
    assertEquals(vpnGatewayPrototypeVpnGatewayRegionalAvailabilityModeByMemberVpnGatewayRegionalAvailabilityModeByMemberVpnGatewayRouteModePrototypeModel.advertisedCidrs(), java.util.Arrays.asList("192.168.3.0/24"));
    assertEquals(vpnGatewayPrototypeVpnGatewayRegionalAvailabilityModeByMemberVpnGatewayRegionalAvailabilityModeByMemberVpnGatewayRouteModePrototypeModel.localAsn(), Long.valueOf("64520"));
    assertEquals(vpnGatewayPrototypeVpnGatewayRegionalAvailabilityModeByMemberVpnGatewayRegionalAvailabilityModeByMemberVpnGatewayRouteModePrototypeModel.mode(), "route");

    String json = TestUtilities.serialize(vpnGatewayPrototypeVpnGatewayRegionalAvailabilityModeByMemberVpnGatewayRegionalAvailabilityModeByMemberVpnGatewayRouteModePrototypeModel);

    VPNGatewayPrototypeVPNGatewayRegionalAvailabilityModeByMemberVPNGatewayRegionalAvailabilityModeByMemberVPNGatewayRouteModePrototype vpnGatewayPrototypeVpnGatewayRegionalAvailabilityModeByMemberVpnGatewayRegionalAvailabilityModeByMemberVpnGatewayRouteModePrototypeModelNew = TestUtilities.deserialize(json, VPNGatewayPrototypeVPNGatewayRegionalAvailabilityModeByMemberVPNGatewayRegionalAvailabilityModeByMemberVPNGatewayRouteModePrototype.class);
    assertTrue(vpnGatewayPrototypeVpnGatewayRegionalAvailabilityModeByMemberVpnGatewayRegionalAvailabilityModeByMemberVpnGatewayRouteModePrototypeModelNew instanceof VPNGatewayPrototypeVPNGatewayRegionalAvailabilityModeByMemberVPNGatewayRegionalAvailabilityModeByMemberVPNGatewayRouteModePrototype);
    assertEquals(vpnGatewayPrototypeVpnGatewayRegionalAvailabilityModeByMemberVpnGatewayRegionalAvailabilityModeByMemberVpnGatewayRouteModePrototypeModelNew.name(), "my-vpn-gateway");
    assertEquals(vpnGatewayPrototypeVpnGatewayRegionalAvailabilityModeByMemberVpnGatewayRegionalAvailabilityModeByMemberVpnGatewayRouteModePrototypeModelNew.resourceGroup().toString(), resourceGroupIdentityModel.toString());
    assertEquals(vpnGatewayPrototypeVpnGatewayRegionalAvailabilityModeByMemberVpnGatewayRegionalAvailabilityModeByMemberVpnGatewayRouteModePrototypeModelNew.availabilityMode(), "regional");
    assertEquals(vpnGatewayPrototypeVpnGatewayRegionalAvailabilityModeByMemberVpnGatewayRegionalAvailabilityModeByMemberVpnGatewayRouteModePrototypeModelNew.localAsn(), Long.valueOf("64520"));
    assertEquals(vpnGatewayPrototypeVpnGatewayRegionalAvailabilityModeByMemberVpnGatewayRegionalAvailabilityModeByMemberVpnGatewayRouteModePrototypeModelNew.mode(), "route");
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testVPNGatewayPrototypeVPNGatewayRegionalAvailabilityModeByMemberVPNGatewayRegionalAvailabilityModeByMemberVPNGatewayRouteModePrototypeError() throws Throwable {
    new VPNGatewayPrototypeVPNGatewayRegionalAvailabilityModeByMemberVPNGatewayRegionalAvailabilityModeByMemberVPNGatewayRouteModePrototype.Builder().build();
  }

}