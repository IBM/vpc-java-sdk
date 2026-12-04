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

import com.google.gson.annotations.SerializedName;
import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * VPNGatewayMemberPrototype.
 */
public class VPNGatewayMemberPrototype extends GenericModel {

  @SerializedName("private_ip")
  protected VPNGatewayMemberPrivateIPPrototype privateIp;

  /**
   * Builder.
   */
  public static class Builder {
    private VPNGatewayMemberPrivateIPPrototype privateIp;

    /**
     * Instantiates a new Builder from an existing VPNGatewayMemberPrototype instance.
     *
     * @param vpnGatewayMemberPrototype the instance to initialize the Builder with
     */
    private Builder(VPNGatewayMemberPrototype vpnGatewayMemberPrototype) {
      this.privateIp = vpnGatewayMemberPrototype.privateIp;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Instantiates a new builder with required properties.
     *
     * @param privateIp the privateIp
     */
    public Builder(VPNGatewayMemberPrivateIPPrototype privateIp) {
      this.privateIp = privateIp;
    }

    /**
     * Builds a VPNGatewayMemberPrototype.
     *
     * @return the new VPNGatewayMemberPrototype instance
     */
    public VPNGatewayMemberPrototype build() {
      return new VPNGatewayMemberPrototype(this);
    }

    /**
     * Set the privateIp.
     *
     * @param privateIp the privateIp
     * @return the VPNGatewayMemberPrototype builder
     */
    public Builder privateIp(VPNGatewayMemberPrivateIPPrototype privateIp) {
      this.privateIp = privateIp;
      return this;
    }
  }

  protected VPNGatewayMemberPrototype() { }

  protected VPNGatewayMemberPrototype(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.privateIp,
      "privateIp cannot be null");
    privateIp = builder.privateIp;
  }

  /**
   * New builder.
   *
   * @return a VPNGatewayMemberPrototype builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the privateIp.
   *
   * The identity of the subnet the VPN Gateway member will reside in.
   *
   * A reserved IP will be allocated from the specified `subnet` and assigned to the VPN
   * gateway member.
   *
   * @return the privateIp
   */
  public VPNGatewayMemberPrivateIPPrototype privateIp() {
    return privateIp;
  }
}

