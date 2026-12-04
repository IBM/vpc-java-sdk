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
import com.ibm.cloud.is.vpc.v1.model.VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayRouteModePrototype;
import com.ibm.cloud.is.vpc.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayRouteModePrototype model.
 */
public class VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayRouteModePrototypeTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testVPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayRouteModePrototype() throws Throwable {
    ResourceGroupIdentityById resourceGroupIdentityModel = new ResourceGroupIdentityById.Builder()
      .id("fee82deba12e4c0fb69c3b09d1f12345")
      .build();
    assertEquals(resourceGroupIdentityModel.id(), "fee82deba12e4c0fb69c3b09d1f12345");

    SubnetIdentityById subnetIdentityModel = new SubnetIdentityById.Builder()
      .id("0717-7ec86020-1c6e-4889-b3f0-a15f2e50f87e")
      .build();
    assertEquals(subnetIdentityModel.id(), "0717-7ec86020-1c6e-4889-b3f0-a15f2e50f87e");

    VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayRouteModePrototype vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayRouteModePrototypeModel = new VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayRouteModePrototype.Builder()
      .name("my-vpn-gateway")
      .resourceGroup(resourceGroupIdentityModel)
      .availabilityMode("zonal")
      .subnet(subnetIdentityModel)
      .advertisedCidrs(java.util.Arrays.asList("192.168.3.0/24"))
      .localAsn(Long.valueOf("64520"))
      .mode("route")
      .build();
    assertEquals(vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayRouteModePrototypeModel.name(), "my-vpn-gateway");
    assertEquals(vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayRouteModePrototypeModel.resourceGroup(), resourceGroupIdentityModel);
    assertEquals(vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayRouteModePrototypeModel.availabilityMode(), "zonal");
    assertEquals(vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayRouteModePrototypeModel.subnet(), subnetIdentityModel);
    assertEquals(vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayRouteModePrototypeModel.advertisedCidrs(), java.util.Arrays.asList("192.168.3.0/24"));
    assertEquals(vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayRouteModePrototypeModel.localAsn(), Long.valueOf("64520"));
    assertEquals(vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayRouteModePrototypeModel.mode(), "route");

    String json = TestUtilities.serialize(vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayRouteModePrototypeModel);

    VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayRouteModePrototype vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayRouteModePrototypeModelNew = TestUtilities.deserialize(json, VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayRouteModePrototype.class);
    assertTrue(vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayRouteModePrototypeModelNew instanceof VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayRouteModePrototype);
    assertEquals(vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayRouteModePrototypeModelNew.name(), "my-vpn-gateway");
    assertEquals(vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayRouteModePrototypeModelNew.resourceGroup().toString(), resourceGroupIdentityModel.toString());
    assertEquals(vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayRouteModePrototypeModelNew.availabilityMode(), "zonal");
    assertEquals(vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayRouteModePrototypeModelNew.subnet().toString(), subnetIdentityModel.toString());
    assertEquals(vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayRouteModePrototypeModelNew.localAsn(), Long.valueOf("64520"));
    assertEquals(vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayRouteModePrototypeModelNew.mode(), "route");
  }

  @Test(expectedExceptions = IllegalArgumentException.class)
  public void testVPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayRouteModePrototypeError() throws Throwable {
    new VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayRouteModePrototype.Builder().build();
  }

}