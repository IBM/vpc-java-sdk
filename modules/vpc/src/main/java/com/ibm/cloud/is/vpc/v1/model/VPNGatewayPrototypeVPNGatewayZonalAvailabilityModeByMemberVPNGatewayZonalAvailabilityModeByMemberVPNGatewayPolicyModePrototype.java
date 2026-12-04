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
 * VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeByMemberVPNGatewayZonalAvailabilityModeByMemberVPNGatewayPolicyModePrototype.
 */
public class VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeByMemberVPNGatewayZonalAvailabilityModeByMemberVPNGatewayPolicyModePrototype extends VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeByMember {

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
    private List<VPNGatewayMemberPrototype> members;
    private String mode;

    /**
     * Instantiates a new Builder from an existing VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeByMemberVPNGatewayZonalAvailabilityModeByMemberVPNGatewayPolicyModePrototype instance.
     *
     * @param vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeByMemberVpnGatewayZonalAvailabilityModeByMemberVpnGatewayPolicyModePrototype the instance to initialize the Builder with
     */
    public Builder(VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeByMember vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeByMemberVpnGatewayZonalAvailabilityModeByMemberVpnGatewayPolicyModePrototype) {
      this.name = vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeByMemberVpnGatewayZonalAvailabilityModeByMemberVpnGatewayPolicyModePrototype.name;
      this.resourceGroup = vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeByMemberVpnGatewayZonalAvailabilityModeByMemberVpnGatewayPolicyModePrototype.resourceGroup;
      this.availabilityMode = vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeByMemberVpnGatewayZonalAvailabilityModeByMemberVpnGatewayPolicyModePrototype.availabilityMode;
      this.members = vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeByMemberVpnGatewayZonalAvailabilityModeByMemberVpnGatewayPolicyModePrototype.members;
      this.mode = vpnGatewayPrototypeVpnGatewayZonalAvailabilityModeByMemberVpnGatewayZonalAvailabilityModeByMemberVpnGatewayPolicyModePrototype.mode;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Instantiates a new builder with required properties.
     *
     * @param members the members
     * @param mode the mode
     */
    public Builder(List<VPNGatewayMemberPrototype> members, String mode) {
      this.members = members;
      this.mode = mode;
    }

    /**
     * Builds a VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeByMemberVPNGatewayZonalAvailabilityModeByMemberVPNGatewayPolicyModePrototype.
     *
     * @return the new VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeByMemberVPNGatewayZonalAvailabilityModeByMemberVPNGatewayPolicyModePrototype instance
     */
    public VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeByMemberVPNGatewayZonalAvailabilityModeByMemberVPNGatewayPolicyModePrototype build() {
      return new VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeByMemberVPNGatewayZonalAvailabilityModeByMemberVPNGatewayPolicyModePrototype(this);
    }

    /**
     * Adds a new element to members.
     *
     * @param members the new element to be added
     * @return the VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeByMemberVPNGatewayZonalAvailabilityModeByMemberVPNGatewayPolicyModePrototype builder
     */
    public Builder addMembers(VPNGatewayMemberPrototype members) {
      com.ibm.cloud.sdk.core.util.Validator.notNull(members,
        "members cannot be null");
      if (this.members == null) {
        this.members = new ArrayList<VPNGatewayMemberPrototype>();
      }
      this.members.add(members);
      return this;
    }

    /**
     * Set the name.
     *
     * @param name the name
     * @return the VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeByMemberVPNGatewayZonalAvailabilityModeByMemberVPNGatewayPolicyModePrototype builder
     */
    public Builder name(String name) {
      this.name = name;
      return this;
    }

    /**
     * Set the resourceGroup.
     *
     * @param resourceGroup the resourceGroup
     * @return the VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeByMemberVPNGatewayZonalAvailabilityModeByMemberVPNGatewayPolicyModePrototype builder
     */
    public Builder resourceGroup(ResourceGroupIdentity resourceGroup) {
      this.resourceGroup = resourceGroup;
      return this;
    }

    /**
     * Set the availabilityMode.
     *
     * @param availabilityMode the availabilityMode
     * @return the VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeByMemberVPNGatewayZonalAvailabilityModeByMemberVPNGatewayPolicyModePrototype builder
     */
    public Builder availabilityMode(String availabilityMode) {
      this.availabilityMode = availabilityMode;
      return this;
    }

    /**
     * Set the members.
     * Existing members will be replaced.
     *
     * @param members the members
     * @return the VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeByMemberVPNGatewayZonalAvailabilityModeByMemberVPNGatewayPolicyModePrototype builder
     */
    public Builder members(List<VPNGatewayMemberPrototype> members) {
      this.members = members;
      return this;
    }

    /**
     * Set the mode.
     *
     * @param mode the mode
     * @return the VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeByMemberVPNGatewayZonalAvailabilityModeByMemberVPNGatewayPolicyModePrototype builder
     */
    public Builder mode(String mode) {
      this.mode = mode;
      return this;
    }
  }

  protected VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeByMemberVPNGatewayZonalAvailabilityModeByMemberVPNGatewayPolicyModePrototype() { }

  protected VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeByMemberVPNGatewayZonalAvailabilityModeByMemberVPNGatewayPolicyModePrototype(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.members,
      "members cannot be null");
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.mode,
      "mode cannot be null");
    name = builder.name;
    resourceGroup = builder.resourceGroup;
    availabilityMode = builder.availabilityMode;
    members = builder.members;
    mode = builder.mode;
  }

  /**
   * New builder.
   *
   * @return a VPNGatewayPrototypeVPNGatewayZonalAvailabilityModeByMemberVPNGatewayZonalAvailabilityModeByMemberVPNGatewayPolicyModePrototype builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }
}

