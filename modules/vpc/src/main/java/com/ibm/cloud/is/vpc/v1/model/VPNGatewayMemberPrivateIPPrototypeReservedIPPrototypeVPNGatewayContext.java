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
 * VPNGatewayMemberPrivateIPPrototypeReservedIPPrototypeVPNGatewayContext.
 */
public class VPNGatewayMemberPrivateIPPrototypeReservedIPPrototypeVPNGatewayContext extends VPNGatewayMemberPrivateIPPrototype {


  /**
   * Builder.
   */
  public static class Builder {
    private SubnetIdentity subnet;

    /**
     * Instantiates a new Builder from an existing VPNGatewayMemberPrivateIPPrototypeReservedIPPrototypeVPNGatewayContext instance.
     *
     * @param vpnGatewayMemberPrivateIpPrototypeReservedIpPrototypeVpnGatewayContext the instance to initialize the Builder with
     */
    public Builder(VPNGatewayMemberPrivateIPPrototype vpnGatewayMemberPrivateIpPrototypeReservedIpPrototypeVpnGatewayContext) {
      this.subnet = vpnGatewayMemberPrivateIpPrototypeReservedIpPrototypeVpnGatewayContext.subnet;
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
     * Builds a VPNGatewayMemberPrivateIPPrototypeReservedIPPrototypeVPNGatewayContext.
     *
     * @return the new VPNGatewayMemberPrivateIPPrototypeReservedIPPrototypeVPNGatewayContext instance
     */
    public VPNGatewayMemberPrivateIPPrototypeReservedIPPrototypeVPNGatewayContext build() {
      return new VPNGatewayMemberPrivateIPPrototypeReservedIPPrototypeVPNGatewayContext(this);
    }

    /**
     * Set the subnet.
     *
     * @param subnet the subnet
     * @return the VPNGatewayMemberPrivateIPPrototypeReservedIPPrototypeVPNGatewayContext builder
     */
    public Builder subnet(SubnetIdentity subnet) {
      this.subnet = subnet;
      return this;
    }
  }

  protected VPNGatewayMemberPrivateIPPrototypeReservedIPPrototypeVPNGatewayContext() { }

  protected VPNGatewayMemberPrivateIPPrototypeReservedIPPrototypeVPNGatewayContext(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.subnet,
      "subnet cannot be null");
    subnet = builder.subnet;
  }

  /**
   * New builder.
   *
   * @return a VPNGatewayMemberPrivateIPPrototypeReservedIPPrototypeVPNGatewayContext builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }
}

