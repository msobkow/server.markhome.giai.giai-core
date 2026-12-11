/*
 *	server.markhome.giai - Guided Intelligence Architecture Implementation v1.1 Core Services - giai-core
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *
 *	The core foundation library is Licensed under the GNU Library General Public License, Version 3.0 or later with classpath exception, or under a Commercial
 *	License purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal requirements for your product
 *	and tool development plans, arrange payment using Canadian legal currency transfer facilities, and receive your customized Commercial License granting permission
 *	to privately and commercially extend and enhance the GNU Library GPL 3.0 or later licensed code base that comprises giai-core.
 *
 *	GiAI is an "ethical" projects because all of the source code requires that users, developers, integrators, or distributors of any
 *	kind rely on from this code base must comply with International Human Rights Treaties as signed on to by Canada and interpreted
 *	by our Supreme Court of Canada, usually through Canadian Charter of Rights cases. The Canadian Charter of Rights isn't a perfect
 *	document, but in combination with our Treaty Agreements and Supreme Court interpretations, it provides solid guarantees of mutual
 *	respect, a healthy environment, the opportunities for personal growth and gain, the right to own property, the right to make political
 *	and religious choices as you see fit, and to expect to be treated with a modicum of courtesy in public. These rights don't just apply
 *	to Canadian Citizens, but to anybody who is in Canada that is a Human Being regardless of race, creed, sex, or sexual orientation.
 *
 *	Our Human Rights are a key aspect of what it means to be Canadian.
 *
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your organization is rebranded, merged, or restructured, or if
 *	you violate International or Canadian Legal Restrictions on Software Development and Deployment.
 *
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
 *
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *
 *	Samples of the Commercial License permission grants are available at the following URLs.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/sample-giai-v1_1-ethical-development-license.txt
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/sample-giai-v1_1-ethical-deployment-license.txt
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/sample-giai-v1_1-ethical-distribution-license.txt
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/sample-giai-v1_1-transferrable-ethical-license.txt
 *
 *	The samples do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *
 *	You may obtain a copy of the GNU Library General Public License at:
 *
 *		http://gnu.org/
 *
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, and Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mark.sobkow@gmail.com.
 *
 *	SPDX-License-Identifier: LGPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.core;

import org.teavm.jso.JSExport;
import org.teavm.jso.JSObject;
import org.teavm.jso.JSProperty;

import java.time.*;

import java.util.*;

/**
 *	The IGiAIMtMap interface specifies the get(key k) and set(key k, expected, value) methods for maps of key-value data.
 *
 *	@since 2026
 *	@author Mark Sobkow (mark.sobkow@gmail.com)
 */
public interface IGiAIMtMap extends IGiAIAnyObj {

	/**
	 *	The service singleton has to be thread-safe.
	 */
	@JSProperty
	static final IGiAIMtReference singleton = IGiAIMtReference.getService().getInstance(null);

	/**
	 *	Get the service singleton.
	 *
	 *	@return The service singleton.
	 */
	@JSExport
	public static IGiAIMtMap getService() {
		IGiAIMtMap ref = ((IGiAIMtMap)(singleton.get()));
		if (ref == null) {
			ref = new GiAIMtMap();
			singleton.set(null, ref);
			ref = ((IGiAIMtMap)(singleton.get()));
		}
		return(ref);
	}

	/**
	 *	The LibEntry object for a package always defines the OIDs for the package.
	 */
	public static final long GiAIMTMAP_OID = IGiAIAnyObj.MtMapOid;

	/**
	 *	Get the Oid value that implementations return to identify their class.  Note that you cannot count on an interface always returning the same Oid; only concrete implementations will return the same Oid values. Oids are unique in the runtime; one per instantiable class and a minimum of one per interface.
	 *
	 *	@return Oid value implementations return to identify their class.
	 */
	@JSExport
	public static long getOid() {
		return(GiAIMTMAP_OID);
	}

	/**
	 *	Get an instance that provides the service method implementations.
	 *
	 *	@return An instance that provides the service method implementations.
	 */
	@JSExport
	public IGiAIMtMap getInstance();

	/**
	 *	Get an instance that provides the service method implementations.
	 *
	 *	@param size Initial size of the map created.
	 *
	 *	@return An instance that provides the service method implementations.
	 */
	@JSExport
	public IGiAIMtMap getInstance(int size);

	/**
	 *	Get an instance that provides the service method implementations.
	 *
	 *	@param size Initial size of the map created.
	 *	@param loadFactor The load factor is the ratio of occupied to unoccupied slots. Thus a load factor of 0.8 means 80 percent occupied slots to 20 percent unoccupied slots for the initial map instance created.
	 *
	 *	@return An instance that provides the service method implementations.
	 */
	@JSExport
	public IGiAIMtMap getInstance(int size, float loadFactor);

	/**
	 *	Get an instance that provides the service method implementations specifying the initial Reference value.
	 *
	 *	@param initValue The value to use to initialize the value of the newly created instance.
	 *
	 *	@return The IGiAIMtMap instance that provides the service method implementations.
	 */
	 @JSExport
	 public IGiAIMtMap getInstance(IGiAIMtMap initValue);

	/**
	 *	Get an instance that provides the service method implementations specifying the initial Reference value.
	 *
	 *	@param objs A List of IGiAIAnyObj instances, whose getPKey() methods will be invoked to retrieve their values for <i>k</i>, and the instance used as the value to add to the map.
	 *
	 *	@return The IGiAIMtMap instance that provides the service method implementations, pre-populated with the elements of the instances in <i>objs,</i> but only the first value of getPKey() for each entry is retained; any subsequent instances keyed by the same key value are ignored.
	 */
	 @JSExport
	 public IGiAIMtMap getInstance(List<IGiAIAnyObj> objs);

	/**
	 *	Get an instance that provides the service method implementations specifying the initial Reference value.
	 *
	 *	@param objs A List of IGiAIAnyObj instances, whose getPKey() methods will be invoked to retrieve their values for <i>k</i>, and the instance used as the value to add to the map.
	 *	@param size Initial size of the map created; must be at least <tt>objs.size()</tt>.
	 *
	 *	@return The IGiAIMtMap instance that provides the service method implementations, pre-populated with the elements of the instances in <i>objs,</i> but only the first value of getPKey() for each entry is retained; any subsequent instances keyed by the same key value are ignored.
	 */
	 @JSExport
	 public IGiAIMtMap getInstance(List<IGiAIAnyObj> objs, int size);

	/**
	 *	Get an instance that provides the service method implementations specifying the initial Reference value.
	 *
	 *	@param objs A List of IGiAIAnyObj instances, whose getPKey() methods will be invoked to retrieve their values for <i>k</i>, and the instance used as the value to add to the map.
	 *	@param size Initial size of the map created; must be at least <tt>objs.size()</tt>.
	 *	@param loadFactor The load factor is the ratio of occupied to unoccupied slots. Thus a load factor of 0.8 means 80 percent occupied slots to 20 percent unoccupied slots for the initial map instance created.
	 *
	 *	@return The IGiAIMtMap instance that provides the service method implementations, pre-populated with the elements of the instances in <i>objs,</i> but only the first value of getPKey() for each entry is retained; any subsequent instances keyed by the same key value are ignored.
	 */
	 @JSExport
	 public IGiAIMtMap getInstance(List<IGiAIAnyObj> objs, int size, float loadFactor);

	/**
	 *	Add the <i>value</i> with the key <i>k</i> to the map if the key isn't already present.
	 *
	 *	@param k The key of the key-value pair being potentially added.
	 *	@param value The value to be referenced in the future if the key isn't currently present.
	 *
	 *	@return The value this instance references after attempting to add the value; it may be either the value passed in or a completely different reference that the key already was mapped to.
	 */
	@JSProperty
	public IGiAIAnyObj putIfAbsent(IGiAIAnyObj k, IGiAIAnyObj value);

	/**
	 *	Put the <i>value</i> for the key <i>k</i> to reference if the current value of the keyed pair matches <i>expected</i>. Synonymous with set(k,e,v).
	 *
	 *	@param k The key of the key-value pair being updated
	 *	@param expected The value expected to be referenced if the value is to be changed.
	 *	@param value The value to be referenced in the future if the current value matches expected.
	 *
	 *	@return The value this instance references after attempting to change the value; it may be either the value passed in or a completely different reference previously referenced by this map.
	 */
	@JSProperty
	public IGiAIAnyObj put(IGiAIAnyObj k, IGiAIAnyObj expected, IGiAIAnyObj value);

	/**
	 *	Get the value currently referenced for the key <i>k</i>.
	 *
	 *	@param k The key of the key-value pair being searched for.
	 *
	 *	@return The currently referenced value for key <i>k</i> if present.
	 */
	@JSProperty
	public IGiAIAnyObj get(IGiAIAnyObj k);

	/**
	 *	Set the <i>value</i> the key <i>k</i> is to reference if the current value of the keyed value matches <i>expected</i>. Synonymous with put(k,e,v).
	 *
	 *	@param k The key of the key-value pair being set/replaced
	 *	@param expected The value expected to be referenced if the value is to be changed.
	 *	@param value The value to be referenced in the future if the current value matches expected.
	 *
	 *	@return The value this instance references after attempting to change the value; it may be either the value passed in or a completely different reference previously referenced by this map.
	 */
	@JSProperty
	public IGiAIAnyObj set(IGiAIAnyObj k, IGiAIAnyObj expected, IGiAIAnyObj value);
}
