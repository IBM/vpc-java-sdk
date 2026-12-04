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

import java.util.ArrayList;
import java.util.List;

/**
 * VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayRouteModePrototype.
 */
public class VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayRouteModePrototype extends VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnet {

  /**
   * The availability mode of the VPN gateway:
   * - `zonal`: The VPN gateway is deployed in a single zone in the region. Availability is
   *   limited to that zone.
   */
  public interface AvailabilityMode {
    /** zonal. */
    String ZONAL = "zonal";
  }

  /**
   * The mode for this VPN gateway.
   */
  public interface Mode {
    /** route. */
    String ROUTE = "route";
  }


  /**
   * Builder.
   */
  public static class Builder {
    private String name;
    private ResourceGroupIdentity resourceGroup;
    private String availabilityMode;
    private SubnetIdentity subnet;
    private List<String> advertisedCidrs;
    private Long localAsn;
    private String mode;

    /**
     * Instantiates a new Builder from an existing VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayRouteModePrototype instance.
     *
     * @param vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayRouteModePrototype the instance to initialize the Builder with
     */
    public Builder(VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnet vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayRouteModePrototype) {
      this.name = vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayRouteModePrototype.name;
      this.resourceGroup = vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayRouteModePrototype.resourceGroup;
      this.availabilityMode = vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayRouteModePrototype.availabilityMode;
      this.subnet = vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayRouteModePrototype.subnet;
      this.advertisedCidrs = vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayRouteModePrototype.advertisedCidrs;
      this.localAsn = vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayRouteModePrototype.localAsn;
      this.mode = vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayRouteModePrototype.mode;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Instantiates a new builder with required properties.
     *
     * @param subnet the subnet
     */
    public Builder(SubnetIdentity subnet) {
      this.subnet = subnet;
    }

    /**
     * Builds a VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayRouteModePrototype.
     *
     * @return the new VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayRouteModePrototype instance
     */
    public VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayRouteModePrototype build() {
      return new VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayRouteModePrototype(this);
    }

    /**
     * Adds a new element to advertisedCidrs.
     *
     * @param advertisedCidrs the new element to be added
     * @return the VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayRouteModePrototype builder
     */
    public Builder addAdvertisedCidrs(String advertisedCidrs) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(advertisedCidrs,
        "advertisedCidrs cannot be null");
      if (this.advertisedCidrs == null) {
        this.advertisedCidrs = new ArrayList<String>();
      }
      this.advertisedCidrs.add(advertisedCidrs);
      return this;
    }

    /**
     * Set the name.
     *
     * @param name the name
     * @return the VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayRouteModePrototype builder
     */
    public Builder name(String name) {
      this.name = name;
      return this;
    }

    /**
     * Set the resourceGroup.
     *
     * @param resourceGroup the resourceGroup
     * @return the VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayRouteModePrototype builder
     */
    public Builder resourceGroup(ResourceGroupIdentity resourceGroup) {
      this.resourceGroup = resourceGroup;
      return this;
    }

    /**
     * Set the availabilityMode.
     *
     * @param availabilityMode the availabilityMode
     * @return the VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayRouteModePrototype builder
     */
    public Builder availabilityMode(String availabilityMode) {
      this.availabilityMode = availabilityMode;
      return this;
    }

    /**
     * Set the subnet.
     *
     * @param subnet the subnet
     * @return the VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayRouteModePrototype builder
     */
    public Builder subnet(SubnetIdentity subnet) {
      this.subnet = subnet;
      return this;
    }

    /**
     * Set the advertisedCidrs.
     * Existing advertisedCidrs will be replaced.
     *
     * @param advertisedCidrs the advertisedCidrs
     * @return the VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayRouteModePrototype builder
     */
    public Builder advertisedCidrs(List<String> advertisedCidrs) {
      this.advertisedCidrs = advertisedCidrs;
      return this;
    }

    /**
     * Set the localAsn.
     *
     * @param localAsn the localAsn
     * @return the VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayRouteModePrototype builder
     */
    public Builder localAsn(long localAsn) {
      this.localAsn = localAsn;
      return this;
    }

    /**
     * Set the mode.
     *
     * @param mode the mode
     * @return the VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayRouteModePrototype builder
     */
    public Builder mode(String mode) {
      this.mode = mode;
      return this;
    }
  }

  protected VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayRouteModePrototype() { }

  protected VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayRouteModePrototype(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.subnet,
      "subnet cannot be null");
    name = builder.name;
    resourceGroup = builder.resourceGroup;
    availabilityMode = builder.availabilityMode;
    subnet = builder.subnet;
    advertisedCidrs = builder.advertisedCidrs;
    localAsn = builder.localAsn;
    mode = builder.mode;
  }

  /**
   * New builder.
   *
   * @return a VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayRouteModePrototype builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }
}

