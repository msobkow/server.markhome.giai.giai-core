/*
 *	server.markhome.giai.v1_1.core - Guided Intelligence Architecture Implementation v1.1 Core Services
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mail:mark.sobkow@gmail.com)
 *
 *	LICENSE INFORMATION
 *
 *	The GiAI 1.1 giai-core components are Licensed under the GiAI Ethical Library General Public License, Version 1.1 or later, or under a GiAI Ethical Commercial License,
 *	Version 1.1 or later (see samples for details about what capabilties each Commercial License grants.) To purchase GiAI 1.1 Ethical Commercial Licenses, contact Mark Stephen
 *	Sobkow at mail:mark.sobkow@gmail.com and negotiate terms to cover your legal requirements for your product and tool development plans, arrange payment using Canadian legal
 *	currency transfer facilities, and receive your customized Commercial License granting permission to extend, enhance, and possibly modify the licensed code.  The specific
 *	terms of the Commercial License grants are negotiated on a per-client basis.
 *
 *	GiAI 1.1 giai-core is an "ethical" project because all of the source code requires that users, developers, integrators, or distributors of any kind rely on code from this code base must
 *	comply with International Human Rights Treaties as signed on to by Canada and interpreted by our Supreme Court of Canada, usually through Canadian Charter of Rights cases.
 *	The Canadian Charter of Rights isn't a perfect document, but in combination with our Treaty Agreements and Supreme Court interpretations, it provides solid guarantees of
 *	mutual respect, a healthy environment, the opportunities for personal growth and gain, the right to own property, the right to make political and religious choices as you
 *	see fit, and to expect to be treated with a modicum of courtesy in public.  These rights don't just apply to Canadian Citizens, but to anybody who is in Canada that is a
 *	Human Being regardless of race, creed, sex, or sexual orientation.  The sole exception I impose to the usual Supreme Court of Canada rulings is that the GiAI Ethical license
 *	DO NOT recognize the use of the "Notwithstanding Clause" of the Canadian Constitution to override the HUMAN RIGHTS guaranteed by the Canadian Charter of Rights. Human Rights
 *	are endemic to being a human being and may NOT be overridden nor taken away at the stroke of a pen by any level of government in Canada or elsewhere.
 *
 *	No exceptions.
 *
 *	Our Human Rights are a key aspect of what it means to be Canadian.
 *
 *	Because the key technologies of GiAI are licensed under Ethical GPL and Ethical LGPL terms, only civilized nations that respect human rights as described by the Canadian
 *	Charter of Rights and interpreted by the Canadian Supreme Court are allowed access to the GiAI technology. If your nation is guilty of war crimes, genocide, invading other
 *	nations, assaulting other nations physically, psychologically, or financially, or any other similar violation of the fundamental human right to life and the pursuit of a
 *	happy, secure, safe environment to enjoy it in, you are denied access until such time as you can demonstrate consistently civilized behaviour and that the systemic Human
 *	Rights Issues with your Nation, State, Territory, Province, District, or Region have been addressed and will not recur. Until such time as the issues have been addressed,
 *	no business, organization, group, department, government, agency, or other legal entity within the boundaries of the affected legal domain has the authority to leverage
 *	or even possess GiAI technology.
 *
 *
 *	COMMERCIAL LICENSE OPTIONS
 *
 *	In the event that you purchase an Ethical Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate International
 *	or Canadian Legal Restrictions on Software Development and Deployment, or if your nation, state, province, or territory violates human rights as described above. An
 *	Ethical Development License grants the right to leverage the GiAI technology on internal projects, usually with internal modifications and changes made to suit the
 *	business environment of the client, but not to deploy or expose the software so implemented for use by external agents of any capacity to the organization. Only
 *	direct employees of the organization may even use the resulting software.
 *
 *	In the event that you purchase an Ethical Commercial Deployment License, you are granted the rights of an Ethical Commercial Development License, and additionally granted
 *	the right to distribute unmodified GiAI code that your application needs so that the general public can access and use your application and code base, including any
 *	organizational or business partners that you may have.
 *
 *	In the event that you purchase an Ethical Commercial Distribution License, you are granted the rights of an Ethical Commercial Deployment License, and additionally
 *	granted the right to distribute GiAI code that has been customized and modified for your application needs so that the general public can access and use your application
 *	and code base.
 *
 *	In the event that you purchase an Ethical Transferrable Commercial License, you are granted the rights of an Ethical Commercial Distribution License, and additionally
 *	granted the rights to transfer your to transfer your Ethical Commercial Distribution License and Code Based to another entity of the same or smaller scope and scale of
 *	service provisioning, divesting yourself of the asset (presumably at a profit to the organization.) If the transferee serves a larger community or is a larger organization,
 *	the terms of the license have to be renegotiated and adjusted accordingly.
 *
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the License or
 *	Commercial License applicable to the source code files in question.
 *
 *	The GiAI Ethical Library General Public License, Version 1.1, the GiAI Ethical General Public License, Version 1.1, and the Samples of the GiAI Commercial License permission
 *	grants, Version 1.1 are available at the following URL.  You should also have received samples of the various GiAI licenses with this module of application code or
 *	driver data as applicable to the module and/or sub-elements of the module.
 *
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-General-Public-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-Library-General-Public-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Development-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Deployment-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Distribution-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Transferrable-Ethical-Commercial-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-GPL-3.0-With-Classpath-Exception-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-LGPL-3.0-With-Classpath-Exception-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/APACHE-2.0-License.txt
 *
 *	You may obtain copies of the General Public License and Library General Public License at the following URL if copies have not been included with this source code module:
 *
 *	    http://gnu.org/
 *
 *	You may obtain copies of the Apache License URL if copies have not been included with this source code module:
 *
 *	    http://apache.org/
 *
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mail:mark.sobkow@gmail.com.
 *
 *	SPDX-License-Identifier: LicenseRef-GiAI-1.1-Ethical-Library-General-Public-License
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
