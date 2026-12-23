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
 *	IGiAIRuntimeException is the base exception interface for the majority of the IGiAI exception interfaces, extending IGiAIAnyObj and providing an enhanded set of signatures based on those specified by Java's RuntimeException instance method and member signatures, adding specialized methods and constructors for language localization and application code argument pattern hooks and support. GiAIRuntimeException implements the constructors and service and instance method signatures of the following see-referenced objects, as well as the additional method signatures specied by the IGiAIRuntimeException interface. The method signatures defined by IGiAIRuntimeException do not Override any of method signatures inherited from JDK, TeaVM, or other third-party interfaces and classes referenced by the method signature specifications in question.
 *
 *	The service singletons and inteface implementations provide thread-safety through the use of the <tt>server.markhome.giai.v3_1.core.IGiAIMt*</tt> services and instances, such as IGiAIMtReference.
 *
 *	The TeaVM supporting interfaces, classes, and tooling require that application code provide standalone method bodies, constants, and static variables for the assets defined by the following modules, interfaces, and classes without overloading any of the service and instance method signatures of TeaVM's see-referenced classes, interfaces, and resources from the <tt>org.teavm.jso.*</tt> packages more than one time each.
 *
 *	@see java.util
 *	@see org.teavm.jso
 *	@see org.teavm.jso.JSObject
 *	@see org.teavm.jso.JSProperty
 *	@see org.teavm.jso.JSExport
 *	@see server.markhome.giai
 *	@see server.markhome.giai.v3_1
 *	@see server.markhome.giai.v3_1.core
 *	@see server.markhome.giai.v3_1.core.IGiAIAnyObj
 *	@see server.markhome.giai.v3_1.core.IGiAIMtReference
 *	@see server.markhome.giai.v3_1.core.IGiAIRuntimeException
 *
 *	@author mark.sobkow@gmail.com
 *	@copyright 2026-2027 Mark Stephen Sobkow
 *	@email mark.sobkow@gmail.com
 *	@since 2026
 */
public interface IGiAIRuntimeException extends IGiAIAnyObj {

	/**
	 *	The IGiAIRuntimeException service singleton.
	 */
	@JSProperty
	static final IGiAIMtReference mtReferenceRuntimeExceptionSingleton = IGiAIMtReference.getMtReferenceService().getMtReferenceInstance(null);

	/**
	 *	Get the IGiAIRuntimeException service singleton which implements the constructors for this class.
	 *
	 *	@return IGiAIRuntimeException The IGiAIRuntimeException service singleton instance implementing the constructors for this class.
	 */
	@JSExport
	public static IGiAIRuntimeException getService() {
		IGiAIRuntimeException ref = ((IGiAIRuntimeException)(mtReferenceRuntimeExceptionSingleton.get()));
		if (ref == null) {
			ref = new GiAIRuntimeException();
			ref = ((IGiAIRuntimeException)mtReferenceRuntimeExceptionSingleton.set(null, ref));
		}
		return(ref);
	}

	/**
	 *	Get a new implementation of a IGiAIRuntimeException implementing the service methods for this class.
	 *
	 *	@return a new instance implementing the exception attribute accessors for this exception class.
	 */
	@JSExport
	public IGiAIRuntimeException getInstance();

	/**
	 *	Get a new implementation an instance implementing the exception attribute accessors for this exception class.
	 *
	 *	@return a new instance implementing the exception attribute accessors for this exception class.
	 *
	 *	@param enMsg Text message body
	 *	@param xMsg Translated text message body
	 *	@param cause Root cause thrown by code
	 */
	@JSExport
	public IGiAIRuntimeException getInstance(String enMsg, String xMsg, Throwable cause);

	/**
	 *	Get a new implementation an instance implementing the exception attribute accessors for this exception class.
	 *
	 *	@return a new instance implementing the exception attribute accessors for this exception class.
	 *
	 *	@param throwingClass The class throwing the exception
	 *	@param methName Method name which is throwing the exception; include a "-variant" distinguishing sub-tag if the method has overloaded implementations and signatures.
	 *	@param enMsg Text message body
	 *	@param xMsg Translated text message body
	 */
	@JSExport
	public IGiAIRuntimeException getInstance(Class<?> throwingClass, String methName, String enMsg, String xMsg);

	/**
	 *	Get a new implementation an instance implementing the exception attribute accessors for this exception class.
	 *
	 *	@return a new instance implementing the exception attribute accessors for this exception class.
	 *
	 *	@param throwingClass The class throwing the exception
	 *	@param methName Method name which is throwing the exception; include a "-variant" distinguishing sub-tag if the method has overloaded implementations and signatures.
	 *	@param enMsg Text message body
	 *	@param xMsg Translated text message body
	 *	@param cause Root cause thrown by code
	 */
	@JSExport
	public IGiAIRuntimeException getInstance(Class<?> throwingClass, String methName, String enMsg, String xMsg, Throwable cause);

	/**
	 *	Get a new implementation an instance implementing the exception attribute accessors for this exception class.
	 *
	 *	@return a new instance implementing the exception attribute accessors for this exception class.
	 *
	 *	@param throwingClass The class throwing the exception
	 *	@param methName Method name which is throwing the exception; include a "-variant" distinguishing sub-tag if the method has overloaded implementations and signatures.
	 *	@param argNo Argument number or index
	 *	@param argName Name of the argument with/causing the exception to be thrown
	 *	@param argObj The object (typically a PKey, Key, or Buff instance) causing the issue
	 *	@param enMsg Text message body
	 *	@param xMsg Translated text message body
	 */
	@JSExport
	public IGiAIRuntimeException getInstance(Class<?> throwingClass, String methName, int argNo, String argName, Object argObj, String enMsg, String xMsg);

	/**
	 *	Get a new implementation an instance implementing the exception attribute accessors for this exception class.
	 *
	 *	@return a new instance implementing the exception attribute accessors for this exception class.
	 *
	 *	@param throwingClass The class throwing the exception
	 *	@param methName Method name which is throwing the exception; include a "-variant" distinguishing sub-tag if the method has overloaded implementations and signatures.
	 *	@param argNo Argument number or index
	 *	@param argName Name of the argument with/causing the exception to be thrown
	 *	@param argObj The object (typically a PKey, Key, or Buff instance) causing the issue
	 *	@param enMsg Text message body
	 *	@param xMsg Translated text message body
	 *	@param cause Root cause thrown by code
	 */
	@JSExport
	public IGiAIRuntimeException getInstance(Class<?> throwingClass, String methName, int argNo, String argName, Object argObj, String enMsg, String xMsg, Throwable cause);

	/**
	 *	Get a new implementation an instance implementing the exception attribute accessors for this exception class.
	 *
	 *	@return a new instance implementing the exception attribute accessors for this exception class.
	 *
	 *	@param throwingClass The class throwing the exception
	 *	@param methName Method name which is throwing the exception; include a "-variant" distinguishing sub-tag if the method has overloaded implementations and signatures.
	 *	@param argNo Argument number or index
	 *	@param argName Name of the argument with/causing the exception to be thrown
	 *	@param argObj The object (typically a PKey, Key, or Buff instance) causing the issue
	 */
	@JSExport
	public IGiAIRuntimeException getInstance(Class<?> throwingClass, String methName, int argNo, String argName, Object argObj);

	/**
	 *	Get a new implementation an instance implementing the exception attribute accessors for this exception class.
	 *
	 *	@return a new instance implementing the exception attribute accessors for this exception class.
	 *
	 *	@param throwingClass The class throwing the exception
	 *	@param methName Method name which is throwing the exception; include a "-variant" distinguishing sub-tag if the method has overloaded implementations and signatures.
	 *	@param argNo Argument number or index
	 *	@param argName Name of the argument with/causing the exception to be thrown
	 *	@param argObj The object (typically a PKey, Key, or Buff instance) causing the issue
	 *	@param cause Root cause thrown by code
	 */
	@JSExport
	public IGiAIRuntimeException getInstance(Class<?> throwingClass, String methName, int argNo, String argName, Object argObj, Throwable cause);

	/**
	 *	Get a new implementation an instance implementing the exception attribute accessors for this exception class.
	 *
	 *	@return a new instance implementing the exception attribute accessors for this exception class.
	 *
	 *	@param enFieldName Field name having the issue
	 *	@param xFieldName Translated field name having the issue
	 *	@param enMsg Text message body
	 *	@param xMsg Translated text message body
	 */
	@JSExport
	public IGiAIRuntimeException getInstance(String enFieldName, String xFieldName, String enMsg, String xMsg);

	/**
	 *	Get a new implementation an instance implementing the exception attribute accessors for this exception class.
	 *
	 *	@return a new instance implementing the exception attribute accessors for this exception class.
	 *
	 *	@param enFieldName Field name having the issue
	 *	@param xFieldName Translated field name having the issue
	 *	@param argNo Argument number or index
	 *	@param argName Name of the argument with/causing the exception to be thrown
	 *	@param argObj The object (typically a PKey, Key, or Buff instance) causing the issue
	 *	@param enMsg Text message body
	 *	@param xMsg Translated text message body
	 */
	@JSExport
	public IGiAIRuntimeException getInstance(String enFieldName, String xFieldName, int argNo, String argName, Object argObj, String enMsg, String xMsg);

	/**
	 *	Get a new implementation an instance implementing the exception attribute accessors for this exception class.
	 *
	 *	@return a new instance implementing the exception attribute accessors for this exception class.
	 *
	 *	@param enFieldName Field name having the issue
	 *	@param xFieldName Translated field name having the issue
	 *	@param argNo Argument number or index
	 *	@param argName Name of the argument with/causing the exception to be thrown
	 *	@param argObj The object (typically a PKey, Key, or Buff instance) causing the issue
	 *	@param enMsg Text message body
	 *	@param xMsg Translated text message body
	 *	@param cause Root cause thrown by code
	 */
	@JSExport
	public IGiAIRuntimeException getInstance(String enFieldName, String xFieldName, int argNo, String argName, Object argObj, String enMsg, String xMsg, Throwable cause);

	/**
	 *	Get a new implementation an instance implementing the exception attribute accessors for this exception class.
	 *
	 *	@return a new instance implementing the exception attribute accessors for this exception class.
	 *
	 *	@param enFieldName Field name having the issue
	 *	@param xFieldName Translated field name having the issue
	 *	@param argNo Argument number or index
	 *	@param argName Name of the argument with/causing the exception to be thrown
	 *	@param argObj The object (typically a PKey, Key, or Buff instance) causing the issue
	 */
	@JSExport
	public IGiAIRuntimeException getInstance(String enFieldName, String xFieldName, int argNo, String argName, Object argObj);

	/**
	 *	Get a new implementation an instance implementing the exception attribute accessors for this exception class.
	 *
	 *	@return a new instance implementing the exception attribute accessors for this exception class.
	 *
	 *	@param enFieldName Field name having the issue
	 *	@param xFieldName Translated field name having the issue
	 *	@param argNo Argument number or index
	 *	@param argName Name of the argument with/causing the exception to be thrown
	 *	@param argObj The object (typically a PKey, Key, or Buff instance) causing the issue
	 *	@param cause Root cause thrown by code
	 */
	@JSExport
	public IGiAIRuntimeException getInstance(String enFieldName, String xFieldName, int argNo, String argName, Object argObj, Throwable cause);

	/**
	 *	Get the source of the exception (either the field name and possible argument number and name, or the class and method with possible argument number and name) if provided. If none was provided, the location information from the inherited exception of the implementation is returned.
	 *
	 *	@return The source of the exception.
	 */
	@JSExport
	public String getSource();

	/**
	 *	Get the English version of the exception message.  If none was provided, the default inherited exception class message is returned.
	 *
	 *	@return The English exception message body.
	 */
	@JSExport
	public String getEnMessage();

	/**
	 *	Get the localized/translated version of the exception message for the exception.  If none was provided, the value returned by <tt>getEnMessage()</tt> is returned.
	 *
	 *	@return The localized/translated exception message body.
	 */
	@JSExport
	public String getXMessage();

	/**
	 *	Get the argument index provided at construction.  If none was provided, 0 is returned.
	 *
	 *	@return The argument index provided at construction or 0.
	 */
	@JSExport
	public int getArgNo();

	/**
	 *	Get the argument name provided at construction.  If none was provided, an empty string is returned.
	 *
	 *	@return The argument name provided at construction or an empty string.
	 */
	@JSExport
	public String getArgName();

	/**
	 *	Get the argument Object value provided at construction.  If none was provided, null is returned.
	 *
	 *	@return The argument object.
	 */
	@JSExport
	public Object getArgObj();
}
