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

import com.ibm.cloud.is.vpc.v1.model.Deleted;
import com.ibm.cloud.is.vpc.v1.model.IP;
import com.ibm.cloud.is.vpc.v1.model.ReservedIPReferenceVPNGatewayMemberContext;
import com.ibm.cloud.is.vpc.v1.model.ResourceGroupReference;
import com.ibm.cloud.is.vpc.v1.model.SubnetReference;
import com.ibm.cloud.is.vpc.v1.model.VPCReference;
import com.ibm.cloud.is.vpc.v1.model.VPNGatewayConnectionReference;
import com.ibm.cloud.is.vpc.v1.model.VPNGatewayHealthReason;
import com.ibm.cloud.is.vpc.v1.model.VPNGatewayLifecycleReason;
import com.ibm.cloud.is.vpc.v1.model.VPNGatewayMember;
import com.ibm.cloud.is.vpc.v1.model.VPNGatewayMemberHealthReason;
import com.ibm.cloud.is.vpc.v1.model.VPNGatewayMemberLifecycleReason;
import com.ibm.cloud.is.vpc.v1.model.VPNGatewayZonalAvailabilityModeVPNGatewayRouteMode;
import com.ibm.cloud.is.vpc.v1.utils.TestUtilities;
import com.ibm.cloud.sdk.core.service.model.FileWithMetadata;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * Unit test class for the VPNGatewayZonalAvailabilityModeVPNGatewayRouteMode model.
 */
public class VPNGatewayZonalAvailabilityModeVPNGatewayRouteModeTest {
  final HashMap<String, InputStream> mockStreamMap = TestUtilities.createMockStreamMap();
  final List<FileWithMetadata> mockListFileWithMetadata = TestUtilities.creatMockListFileWithMetadata();

  @Test
  public void testVPNGatewayZonalAvailabilityModeVPNGatewayRouteMode() throws Throwable {
    VPNGatewayZonalAvailabilityModeVPNGatewayRouteMode vpnGatewayZonalAvailabilityModeVpnGatewayRouteModeModel = new VPNGatewayZonalAvailabilityModeVPNGatewayRouteMode();
    assertNull(vpnGatewayZonalAvailabilityModeVpnGatewayRouteModeModel.getConnections());
    assertNull(vpnGatewayZonalAvailabilityModeVpnGatewayRouteModeModel.getCreatedAt());
    assertNull(vpnGatewayZonalAvailabilityModeVpnGatewayRouteModeModel.getCrn());
    assertNull(vpnGatewayZonalAvailabilityModeVpnGatewayRouteModeModel.getHealthReasons());
    assertNull(vpnGatewayZonalAvailabilityModeVpnGatewayRouteModeModel.getHealthState());
    assertNull(vpnGatewayZonalAvailabilityModeVpnGatewayRouteModeModel.getHref());
    assertNull(vpnGatewayZonalAvailabilityModeVpnGatewayRouteModeModel.getId());
    assertNull(vpnGatewayZonalAvailabilityModeVpnGatewayRouteModeModel.getLifecycleReasons());
    assertNull(vpnGatewayZonalAvailabilityModeVpnGatewayRouteModeModel.getLifecycleState());
    assertNull(vpnGatewayZonalAvailabilityModeVpnGatewayRouteModeModel.getMembers());
    assertNull(vpnGatewayZonalAvailabilityModeVpnGatewayRouteModeModel.getName());
    assertNull(vpnGatewayZonalAvailabilityModeVpnGatewayRouteModeModel.getResourceGroup());
    assertNull(vpnGatewayZonalAvailabilityModeVpnGatewayRouteModeModel.getResourceType());
    assertNull(vpnGatewayZonalAvailabilityModeVpnGatewayRouteModeModel.getVpc());
    assertNull(vpnGatewayZonalAvailabilityModeVpnGatewayRouteModeModel.getAvailabilityMode());
    assertNull(vpnGatewayZonalAvailabilityModeVpnGatewayRouteModeModel.getSubnet());
    assertNull(vpnGatewayZonalAvailabilityModeVpnGatewayRouteModeModel.getAdvertisedCidrs());
    assertNull(vpnGatewayZonalAvailabilityModeVpnGatewayRouteModeModel.getLocalAsn());
    assertNull(vpnGatewayZonalAvailabilityModeVpnGatewayRouteModeModel.getMode());
  }
}