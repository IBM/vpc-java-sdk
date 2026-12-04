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
 * VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayPolicyModePrototype.
 */
public class VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayPolicyModePrototype extends VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnet {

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
    /** policy. */
    String POLICY = "policy";
  }


  /**
   * Builder.
   */
  public static class Builder {
    private String name;
    private ResourceGroupIdentity resourceGroup;
    private String availabilityMode;
    private SubnetIdentity subnet;
    private String mode;

    /**
     * Instantiates a new Builder from an existing VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayPolicyModePrototype instance.
     *
     * @param vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayPolicyModePrototype the instance to initialize the Builder with
     */
    public Builder(VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnet vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayPolicyModePrototype) {
      this.name = vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayPolicyModePrototype.name;
      this.resourceGroup = vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayPolicyModePrototype.resourceGroup;
      this.availabilityMode = vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayPolicyModePrototype.availabilityMode;
      this.subnet = vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayPolicyModePrototype.subnet;
      this.mode = vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayZonalAvailabilityModeBySubnetVpnGatewayPolicyModePrototype.mode;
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
     * @param mode the mode
     */
    public Builder(SubnetIdentity subnet, String mode) {
      this.subnet = subnet;
      this.mode = mode;
    }

    /**
     * Builds a VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayPolicyModePrototype.
     *
     * @return the new VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayPolicyModePrototype instance
     */
    public VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayPolicyModePrototype build() {
      return new VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayPolicyModePrototype(this);
    }

    /**
     * Set the name.
     *
     * @param name the name
     * @return the VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayPolicyModePrototype builder
     */
    public Builder name(String name) {
      this.name = name;
      return this;
    }

    /**
     * Set the resourceGroup.
     *
     * @param resourceGroup the resourceGroup
     * @return the VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayPolicyModePrototype builder
     */
    public Builder resourceGroup(ResourceGroupIdentity resourceGroup) {
      this.resourceGroup = resourceGroup;
      return this;
    }

    /**
     * Set the availabilityMode.
     *
     * @param availabilityMode the availabilityMode
     * @return the VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayPolicyModePrototype builder
     */
    public Builder availabilityMode(String availabilityMode) {
      this.availabilityMode = availabilityMode;
      return this;
    }

    /**
     * Set the subnet.
     *
     * @param subnet the subnet
     * @return the VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayPolicyModePrototype builder
     */
    public Builder subnet(SubnetIdentity subnet) {
      this.subnet = subnet;
      return this;
    }

    /**
     * Set the mode.
     *
     * @param mode the mode
     * @return the VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayPolicyModePrototype builder
     */
    public Builder mode(String mode) {
      this.mode = mode;
      return this;
    }
  }

  protected VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayPolicyModePrototype() { }

  protected VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayPolicyModePrototype(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.subnet,
      "subnet cannot be null");
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.mode,
      "mode cannot be null");
    name = builder.name;
    resourceGroup = builder.resourceGroup;
    availabilityMode = builder.availabilityMode;
    subnet = builder.subnet;
    mode = builder.mode;
  }

  /**
   * New builder.
   *
   * @return a VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayZonalAvailabilityModeBySubnetVPNGatewayPolicyModePrototype builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }
}

