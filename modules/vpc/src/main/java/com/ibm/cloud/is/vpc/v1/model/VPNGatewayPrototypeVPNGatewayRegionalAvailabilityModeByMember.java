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

/**
 * VPNGatewayPrototypeVPNGatewayRegionalAvailabilityModeByMember.
 *
 * Classes which extend this class:
 * - VPNGatewayPrototypeVPNGatewayRegionalAvailabilityModeByMemberVPNGatewayRegionalAvailabilityModeByMemberVPNGatewayRouteModePrototype
 */
public class VPNGatewayPrototypeVPNGatewayRegionalAvailabilityModeByMember extends VPNGatewayPrototype {

  /**
   * The availability mode of the VPN gateway:
   * - `regional`: The VPN gateway is deployed across multiple zones in the region. This mode
   *   provides zone-level redundancy.
   */
  public interface AvailabilityMode {
    /** regional. */
    String REGIONAL = "regional";
  }

  /**
   * The mode for this VPN gateway.
   */
  public interface Mode {
    /** route. */
    String ROUTE = "route";
  }


  protected VPNGatewayPrototypeVPNGatewayRegionalAvailabilityModeByMember() { }
}

