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

import java.math.*;
import java.time.*;
import java.util.*;

/**
 * IGiAIArgumentRangeException indicates that an argument is outside the permitted value range.
 */
public interface IGiAIArgumentRangeException extends IGiAIArgumentException {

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
	public static IGiAIArgumentRangeException getService() {
		IGiAIArgumentRangeException ref = ((IGiAIArgumentRangeException)(singleton.get()));
		if (ref == null) {
			ref = new GiAIArgumentRangeException();
			singleton.set(null, ref);
			ref = ((IGiAIArgumentRangeException)(singleton.get()));
		}
		return(ref);
	}

	/**
	 *	Get an exception instance with the specified English and translated messages.
	 *
	 *	@param enMsg English message text
	 *	@param xMsg Translated message text
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(String enMsg, String xMsg);

	/**
	 *	Get an exception instance with the specified English and translated messages.
	 *
	 *	@param enMsg English message text
	 *	@param xMsg Translated message text
	 *	@param cause Throwable which caused the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(String enMsg, String xMsg, Throwable cause);

	/**
	 *	Get an exception instance with the specified English and translated messages and source.
	 *
	 *	@param throwingClass Class throwing the exception
	 *	@param methName Method name
	 *	@param enMsg English message text
	 *	@param xMsg Translated message text
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(Class<?> throwingClass, String methName, String enMsg, String xMsg);

	/**
	 *	Get an exception instance with the specified English and translated messages and source.
	 *
	 *	@param throwingClass Class throwing the exception
	 *	@param methName Method name
	 *	@param enMsg English message text
	 *	@param xMsg Translated message text
	 *	@param cause Throwable which caused the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(Class<?> throwingClass, String methName, String enMsg, String xMsg, Throwable cause);

	/**
	 *	Get an exception instance with the specified English and translated messages and source.
	 *
	 *	@param enFieldName English field name
	 *	@param xFieldName Translated field name
	 *	@param enMsg English message text
	 *	@param xMsg Translated message text
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(String enFieldName, String xFieldName, String enMsg, String xMsg);

	/**
	 *	Get an exception instance with the specified English and translated messages and source.
	 *
	 *	@param enFieldName English field name
	 *	@param xFieldName Translated field name
	 *	@param methName Method Name
	 *	@param enMsg English message text
	 *	@param xMsg Translated message text
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(String enFieldName, String xFieldName, String methName, String enMsg, String xMsg);

	/**
	 *	Get an exception instance with the specified English and translated messages and source.
	 *
	 *	@param enFieldName English field name
	 *	@param xFieldName Translated field name
	 *	@param methName Method Name
	 *	@param enMsg English message text
	 *	@param xMsg Translated message text
	 *	@param cause Throwable which caused the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(String enFieldName, String xFieldName, String methName, String enMsg, String xMsg, Throwable cause);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param throwingClass The class throwing the exception
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(Class<?> throwingClass, String methName, int argNo, String argName, short argObj, short minValue, short maxValue);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param throwingClass The class throwing the exception
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *	@param cause Throwable which caused the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(Class<?> throwingClass, String methName, int argNo, String argName, short argObj, short minValue, short maxValue, Throwable cause);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param throwingClass The class throwing the exception
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(Class<?> throwingClass, String methName, int argNo, String argName, int argObj, int minValue, int maxValue);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param throwingClass The class throwing the exception
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *	@param cause Throwable which caused the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(Class<?> throwingClass, String methName, int argNo, String argName, int argObj, int minValue, int maxValue, Throwable cause);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param throwingClass The class throwing the exception
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(Class<?> throwingClass, String methName, int argNo, String argName, long argObj, long minValue, long maxValue);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param throwingClass The class throwing the exception
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *	@param cause Throwable which caused the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(Class<?> throwingClass, String methName, int argNo, String argName, long argObj, long minValue, long maxValue, Throwable cause);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param throwingClass The class throwing the exception
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(Class<?> throwingClass, String methName, int argNo, String argName, float argObj, float minValue, float maxValue);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param throwingClass The class throwing the exception
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *	@param cause Throwable which caused the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(Class<?> throwingClass, String methName, int argNo, String argName, float argObj, float minValue, float maxValue, Throwable cause);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param throwingClass The class throwing the exception
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *	@param maxValue Limit enforced by the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(Class<?> throwingClass, String methName, int argNo, String argName, double argObj, double minValue, double maxValue);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param throwingClass The class throwing the exception
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *	@param cause Throwable which caused the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(Class<?> throwingClass, String methName, int argNo, String argName, double argObj, double minValue, double maxValue, Throwable cause);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param throwingClass The class throwing the exception
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(Class<?> throwingClass, String methName, int argNo, String argName, LocalDate argObj, LocalDate minValue, LocalDate maxValue);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param throwingClass The class throwing the exception
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *	@param cause Throwable which caused the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(Class<?> throwingClass, String methName, int argNo, String argName, LocalDate argObj, LocalDate minValue, LocalDate maxValue, Throwable cause);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param throwingClass The class throwing the exception
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(Class<?> throwingClass, String methName, int argNo, String argName, LocalTime argObj, LocalTime minValue, LocalTime maxValue);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param throwingClass The class throwing the exception
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *	@param cause Throwable which caused the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(Class<?> throwingClass, String methName, int argNo, String argName, LocalTime argObj, LocalTime minValue, LocalTime maxValue, Throwable cause);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param throwingClass The class throwing the exception
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(Class<?> throwingClass, String methName, int argNo, String argName, LocalDateTime argObj, LocalDateTime minValue, LocalDateTime maxValue);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param throwingClass The class throwing the exception
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *	@param cause Throwable which caused the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(Class<?> throwingClass, String methName, int argNo, String argName, LocalDateTime argObj, LocalDateTime minValue, LocalDateTime maxValue, Throwable cause);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param throwingClass The class throwing the exception
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(Class<?> throwingClass, String methName, int argNo, String argName, String argObj, String minValue, String maxValue);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param throwingClass The class throwing the exception
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *	@param cause Throwable which caused the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(Class<?> throwingClass, String methName, int argNo, String argName, String argObj, String minValue, String maxValue, Throwable cause);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param throwingClass The class throwing the exception
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(Class<?> throwingClass, String methName, int argNo, String argName, BigDecimal argObj, BigDecimal minValue, BigDecimal maxValue);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param throwingClass The class throwing the exception
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *	@param cause Throwable which caused the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(Class<?> throwingClass, String methName, int argNo, String argName, BigDecimal argObj, BigDecimal minValue, BigDecimal maxValue, Throwable cause);

	/**
	 *	Get an exception instance with the specified English and translated messages.
	 *
	 *	@param throwingClass The class throwing the exception
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param enMsg English message text
	 *	@param xMsg Translated message text
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(Class<?> throwingClass, String methName, int argNo, String argName, Object argObj, String enMsg, String xMsg);

	/**
	 *	Get an exception instance with the specified English and translated messages.
	 *
	 *	@param throwingClass The class throwing the exception
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param enMsg English message text
	 *	@param xMsg Translated message text
	 *	@param cause Throwable which caused the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(Class<?> throwingClass, String methName, int argNo, String argName, Object argObj, String enMsg, String xMsg, Throwable cause);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param throwingClass The class throwing the exception
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(Class<?> throwingClass, String methName, int argNo, String argName, Object argObj, Object minValue, Object maxValue);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param throwingClass The class throwing the exception
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *	@param cause Throwable which caused the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(Class<?> throwingClass, String methName, int argNo, String argName, Object argObj, Object minValue, Object maxValue, Throwable cause);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param enFieldName English field name
	 *	@param xFieldName Translated field name
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(String enFieldName, String xFieldName, String methName, int argNo, String argName, short argObj, short minValue, short maxValue);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param enFieldName English field name
	 *	@param xFieldName Translated field name
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *	@param cause Throwable which caused the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(String enFieldName, String xFieldName, String methName, int argNo, String argName, short argObj, short minValue, short maxValue, Throwable cause);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param enFieldName English field name
	 *	@param xFieldName Translated field name
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(String enFieldName, String xFieldName, String methName, int argNo, String argName, int argObj, int minValue, int maxValue);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param enFieldName English field name
	 *	@param xFieldName Translated field name
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *	@param cause Throwable which caused the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(String enFieldName, String xFieldName, String methName, int argNo, String argName, int argObj, int minValue, int maxValue, Throwable cause);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param enFieldName English field name
	 *	@param xFieldName Translated field name
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(String enFieldName, String xFieldName, String methName, int argNo, String argName, long argObj, long minValue, long maxValue);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param enFieldName English field name
	 *	@param xFieldName Translated field name
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *	@param cause Throwable which caused the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(String enFieldName, String xFieldName, String methName, int argNo, String argName, long argObj, long minValue, long maxValue, Throwable cause);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param enFieldName English field name
	 *	@param xFieldName Translated field name
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(String enFieldName, String xFieldName, String methName, int argNo, String argName, float argObj, float minValue, float maxValue);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param enFieldName English field name
	 *	@param xFieldName Translated field name
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *	@param cause Throwable which caused the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(String enFieldName, String xFieldName, String methName, int argNo, String argName, float argObj, float minValue, float maxValue, Throwable cause);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param enFieldName English field name
	 *	@param xFieldName Translated field name
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(String enFieldName, String xFieldName, String methName, int argNo, String argName, double argObj, double minValue, double maxValue);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param enFieldName English field name
	 *	@param xFieldName Translated field name
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *	@param cause Throwable which caused the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(String enFieldName, String xFieldName, String methName, int argNo, String argName, double argObj, double minValue, double maxValue, Throwable cause);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param enFieldName English field name
	 *	@param xFieldName Translated field name
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(String enFieldName, String xFieldName, String methName, int argNo, String argName, LocalDate argObj, LocalDate minValue, LocalDate maxValue);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param enFieldName English field name
	 *	@param xFieldName Translated field name
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *	@param cause Throwable which caused the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(String enFieldName, String xFieldName, String methName, int argNo, String argName, LocalDate argObj, LocalDate minValue, LocalDate maxValue, Throwable cause);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param enFieldName English field name
	 *	@param xFieldName Translated field name
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(String enFieldName, String xFieldName, String methName, int argNo, String argName, LocalTime argObj, LocalTime minValue, LocalTime maxValue);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param enFieldName English field name
	 *	@param xFieldName Translated field name
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *	@param cause Throwable which caused the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(String enFieldName, String xFieldName, String methName, int argNo, String argName, LocalTime argObj, LocalTime minValue, LocalTime maxValue, Throwable cause);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param enFieldName English field name
	 *	@param xFieldName Translated field name
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(String enFieldName, String xFieldName, String methName, int argNo, String argName, LocalDateTime argObj, LocalDateTime minValue, LocalDateTime maxValue);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param enFieldName English field name
	 *	@param xFieldName Translated field name
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *	@param cause Throwable which caused the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(String enFieldName, String xFieldName, String methName, int argNo, String argName, LocalDateTime argObj, LocalDateTime minValue, LocalDateTime maxValue, Throwable cause);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param enFieldName English field name
	 *	@param xFieldName Translated field name
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(String enFieldName, String xFieldName, String methName, int argNo, String argName, String argObj, String minValue, String maxValue);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param enFieldName English field name
	 *	@param xFieldName Translated field name
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *	@param cause Throwable which caused the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(String enFieldName, String xFieldName, String methName, int argNo, String argName, String argObj, String minValue, String maxValue, Throwable cause);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param enFieldName English field name
	 *	@param xFieldName Translated field name
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(String enFieldName, String xFieldName, String methName, int argNo, String argName, BigDecimal argObj, BigDecimal minValue, BigDecimal maxValue);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param enFieldName English field name
	 *	@param xFieldName Translated field name
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param minValue Minimum limit enforced by the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *	@param cause Throwable which caused the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(String enFieldName, String xFieldName, String methName, int argNo, String argName, BigDecimal argObj, BigDecimal minValue, BigDecimal maxValue, Throwable cause);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param enFieldName English field name
	 *	@param xFieldName Translated field name
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(String enFieldName, String xFieldName, String methName, int argNo, String argName, Object argObj, Object maxValue);

	/**
	 *	Get an exception instance with the default message for the situation.
	 *
	 *	@param enFieldName English field name
	 *	@param xFieldName Translated field name
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param maxValue Maximum limit enforced by the exception
	 *	@param cause Throwable which caused the exception
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(String enFieldName, String xFieldName, String methName, int argNo, String argName, Object argObj, Object maxValue, Throwable cause);

	/**
	 *	Get an exception instance with the specified English and translated messages.
	 *
	 *	@param enFieldName English field name
	 *	@param xFieldName Translated field name
	 *	@param methName Method name
	 *	@param argNo Argument number
	 *	@param argName Argument name
	 *	@param argObj The object (typically a PKey, Key, Buff, or Obj instance) causing the exception
	 *	@param enMsg English message text
	 *	@param xMsg Translated message text
	 *
	 *	@return IGiAIArgumentRangeException A new instance with the specified messages and source.
	 */
	@JSExport
	public IGiAIArgumentRangeException getInstance(String enFieldName, String xFieldName, String methName, int argNo, String argName, Object argObj, String enMsg, String xMsg);

	/**
	 *	Get the source of the exception (either the field name and possible argument number and name, or the class and method with possible argument number and name.)
	 *
	 *	@return The source of the exception.
	 */
	@JSExport
	public String getSource();

	/**
	 *	Get the English version of the exception message.
	 *
	 *	@return The English exception message body.
	 */
	@JSExport
	public String getEnMessage();

	/**
	 *	Get the localized/translated version of the exception message.
	 *
	 *	@return The localized/translated exception message body.
	 */
	@JSExport
	public String getXMessage();

	/**
	 *	Get the argument index provided at construction, if any.
	 *
	 *	@return The argument index provided at construction.
	 */
	@JSExport
	public int getArgNo();

	/**
	 *	Get the argument name provided at construction, if any.
	 *
	 *	@return The argument name provided at construction.
	 */
	@JSExport
	public String getArgName();

	/**
	 *	Get the argument Object value provided at construction, if any.
	 *
	 *	@return The argument object.
	 */
	@JSExport
	public Object getArgValue();

	/**
	 *	Get the argument maximum Object value provided at construction, if any.
	 *
	 *	@return The argument maximum value object.
	 */
	@JSExport
	public Object getMaxValue();

	/**
	 *	Get the argument minimum Object value provided at construction, if any.
	 *
	 *	@return The argument minimum value object.
	 */
	@JSExport
	public Object getMinValue();
}
