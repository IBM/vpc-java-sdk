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

import com.ibm.cloud.sdk.core.service.model.GenericModel;

/**
 * The replaceVpnGatewayMember options.
 */
public class ReplaceVpnGatewayMemberOptions extends GenericModel {

  protected String vpnGatewayId;
  protected String id;
  protected VPNGatewayMemberPrivateIPPrototype privateIp;

  /**
   * Builder.
   */
  public static class Builder {
    private String vpnGatewayId;
    private String id;
    private VPNGatewayMemberPrivateIPPrototype privateIp;

    /**
     * Instantiates a new Builder from an existing ReplaceVpnGatewayMemberOptions instance.
     *
     * @param replaceVpnGatewayMemberOptions the instance to initialize the Builder with
     */
    private Builder(ReplaceVpnGatewayMemberOptions replaceVpnGatewayMemberOptions) {
      this.vpnGatewayId = replaceVpnGatewayMemberOptions.vpnGatewayId;
      this.id = replaceVpnGatewayMemberOptions.id;
      this.privateIp = replaceVpnGatewayMemberOptions.privateIp;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Instantiates a new builder with required properties.
     *
     * @param vpnGatewayId the vpnGatewayId
     * @param id the id
     * @param privateIp the privateIp
     */
    public Builder(String vpnGatewayId, String id, VPNGatewayMemberPrivateIPPrototype privateIp) {
      this.vpnGatewayId = vpnGatewayId;
      this.id = id;
      this.privateIp = privateIp;
    }

    /**
     * Builds a ReplaceVpnGatewayMemberOptions.
     *
     * @return the new ReplaceVpnGatewayMemberOptions instance
     */
    public ReplaceVpnGatewayMemberOptions build() {
      return new ReplaceVpnGatewayMemberOptions(this);
    }

    /**
     * Set the vpnGatewayId.
     *
     * @param vpnGatewayId the vpnGatewayId
     * @return the ReplaceVpnGatewayMemberOptions builder
     */
    public Builder vpnGatewayId(String vpnGatewayId) {
      this.vpnGatewayId = vpnGatewayId;
      return this;
    }

    /**
     * Set the id.
     *
     * @param id the id
     * @return the ReplaceVpnGatewayMemberOptions builder
     */
    public Builder id(String id) {
      this.id = id;
      return this;
    }

    /**
     * Set the privateIp.
     *
     * @param privateIp the privateIp
     * @return the ReplaceVpnGatewayMemberOptions builder
     */
    public Builder privateIp(VPNGatewayMemberPrivateIPPrototype privateIp) {
      this.privateIp = privateIp;
      return this;
    }
  }

  protected ReplaceVpnGatewayMemberOptions() { }

  protected ReplaceVpnGatewayMemberOptions(Builder builder) {
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.vpnGatewayId,
      "vpnGatewayId cannot be empty");
    com.ibm.cloud.sdk.core.util.Validator.notEmpty(builder.id,
      "id cannot be empty");
    com.ibm.cloud.sdk.core.util.Validator.notNull(builder.privateIp,
      "privateIp cannot be null");
    vpnGatewayId = builder.vpnGatewayId;
    id = builder.id;
    privateIp = builder.privateIp;
  }

  /**
   * New builder.
   *
   * @return a ReplaceVpnGatewayMemberOptions builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the vpnGatewayId.
   *
   * The VPN gateway identifier.
   *
   * @return the vpnGatewayId
   */
  public String vpnGatewayId() {
    return vpnGatewayId;
  }

  /**
   * Gets the id.
   *
   * The VPN gateway member identifier.
   *
   * @return the id
   */
  public String id() {
    return id;
  }

  /**
   * Gets the privateIp.
   *
   * The identity of the subnet to which the VPN Gateway member will be relocated.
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

