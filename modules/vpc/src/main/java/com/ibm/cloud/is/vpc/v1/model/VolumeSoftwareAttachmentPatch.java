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

import java.util.Map;

import com.ibm.cloud.sdk.core.service.model.GenericModel;
import com.ibm.cloud.sdk.core.util.GsonSingleton;

/**
 * VolumeSoftwareAttachmentPatch.
 */
public class VolumeSoftwareAttachmentPatch extends GenericModel {

  protected String name;

  /**
   * Builder.
   */
  public static class Builder {
    private String name;

    /**
     * Instantiates a new Builder from an existing VolumeSoftwareAttachmentPatch instance.
     *
     * @param volumeSoftwareAttachmentPatch the instance to initialize the Builder with
     */
    private Builder(VolumeSoftwareAttachmentPatch volumeSoftwareAttachmentPatch) {
      this.name = volumeSoftwareAttachmentPatch.name;
    }

    /**
     * Instantiates a new builder.
     */
    public Builder() {
    }

    /**
     * Builds a VolumeSoftwareAttachmentPatch.
     *
     * @return the new VolumeSoftwareAttachmentPatch instance
     */
    public VolumeSoftwareAttachmentPatch build() {
      return new VolumeSoftwareAttachmentPatch(this);
    }

    /**
     * Set the name.
     *
     * @param name the name
     * @return the VolumeSoftwareAttachmentPatch builder
     */
    public Builder name(String name) {
      this.name = name;
      return this;
    }
  }

  protected VolumeSoftwareAttachmentPatch() { }

  protected VolumeSoftwareAttachmentPatch(Builder builder) {
    name = builder.name;
  }

  /**
   * New builder.
   *
   * @return a VolumeSoftwareAttachmentPatch builder
   */
  public Builder newBuilder() {
    return new Builder(this);
  }

  /**
   * Gets the name.
   *
   * The name for this volume software attachment. The name must not be used by another software attachment for this
   * volume.
   *
   * @return the name
   */
  public String name() {
    return name;
  }

  /**
   * Construct a JSON merge-patch from the VolumeSoftwareAttachmentPatch.
   *
   * Note that properties of the VolumeSoftwareAttachmentPatch with null values are not represented in the constructed
   * JSON merge-patch object, but can be explicitly set afterward to signify a property delete.
   *
   * @return a JSON merge-patch for the VolumeSoftwareAttachmentPatch
   */
  public Map<String, Object> asPatch() {
    return GsonSingleton.getGson().fromJson(this.toString(), Map.class);
  }
}

