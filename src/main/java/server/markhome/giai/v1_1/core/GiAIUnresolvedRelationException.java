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
 * GiAIUnresolvedRelationException is thrown when there is no target object for a foreign key found.
 */
public class GiAIUnresolvedRelationException extends GiAIInvalidStateException implements IGiAIUnresolvedRelationException {

	protected String localMessage = null;

	protected String enRelnType = null;
	protected String xRelnType = null;

	protected String enRelnName = null;
	protected String xRelnName = null;

	protected String enRelnTarget = null;
	protected String xRelnTarget = null;

	protected Object indexKey = null;

	public GiAIUnresolvedRelationException getInstance(
		String enMsg,
		String xMsg)
	{
		super(enMsg);
		this.localMessage = xMsg;
	}

	public GiAIUnresolvedRelationException getInstance(
		String enMsg,
		String xMsg,
		Throwable th)
	{
			super(enMsg, th);
			this.localMessage = xMsg;
	}

	public GiAIUnresolvedRelationException getInstance(
		Class<?> throwingClass,
		String methName,
		String enMsg,
		String xMsg)
	{
		super(String.format(Inz.s("giaicore.GiAIArgumentException.TcmnMsg"),
				throwingClass.getName()	+ ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
				(((enMsg != null) && (enMsg.length() > 0)) ? enMsg : "")));
		this.localMessage = String.format(Inz.x("giaicore.GiAIArgumentException.TcmnMsg"),
				throwingClass.getName()	+ ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
				(((xMsg != null) && (xMsg.length() > 0)) ? xMsg : (enMsg != null && enMsg.length() > 0) ? enMsg : ""));
	}

	public GiAIUnresolvedRelationException getInstance(
		Class<?> throwingClass,
		String methName,
		String enMsg,
		String xMsg,
		Throwable th)
	{
		super(String.format(Inz.s("giaicore.GiAIArgumentException.TcmnMsg"),
				throwingClass.getName()	+ ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
				(((enMsg != null) && (enMsg.length() > 0)) ? enMsg : "")),
				th);
		this.localMessage = String.format(Inz.x("giaicore.GiAIArgumentException.TcmnMsg"),
				throwingClass.getName()	+ ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
				(((xMsg != null) && (xMsg.length() > 0)) ? xMsg : (enMsg != null && enMsg.length() > 0) ? enMsg : ""));
	}

	public GiAIUnresolvedRelationException getInstance(
		Class<?> throwingClass,
		String methName,
		int argNo,
		String argName,
		String enMsg,
		String xMsg)
	{
		super(String.format(Inz.s("giaicore.GiAIArgumentException.TcmnArgMsg"),
				throwingClass.getName()	+ ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
				argNo,
				argName,
				(((enMsg != null) && (enMsg.length() > 0)) ? enMsg	: "")));
		this.localMessage = String.format(Inz.x("giaicore.GiAIArgumentException.TcmnArgMsg"),
				throwingClass.getName()	+ ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
				argNo,
				argName,
				(((enMsg != null) && (enMsg.length() > 0)) ? enMsg	: ""));
	}

	public GiAIUnresolvedRelationException getInstance(
		Class<?> throwingClass,
		String methName,
		int argNo,
		String argName,
		String enMsg,
		String xMsg,
		Throwable th)
	{
		super(String.format(Inz.s("giaicore.GiAIArgumentException.TcmnArgMsg"),
				throwingClass.getName()	+ ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
				argNo,
				argName,
				(((enMsg != null) && (enMsg.length() > 0)) ? enMsg	: "")),
				th);
		this.localMessage = String.format(Inz.x("giaicore.GiAIArgumentException.TcmnArgMsg"),
				throwingClass.getName()	+ ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
				argNo,
				argName,
				(((enMsg != null) && (enMsg.length() > 0)) ? enMsg	: ""));
	}

	public GiAIUnresolvedRelationException getInstance(
		String enFieldName,
		String xFieldName,
		String enMsg,
		String xMsg)
	{
		super(String.format(Inz.s("giaicore.GiAIArgumentException.FldMsg"),
				enFieldName,
				(((enMsg != null) && (enMsg.length() > 0)) ? enMsg	: "")));
		this.localMessage = String.format(Inz.x("giaicore.GiAIArgumentException.FldMsg"),
				(xFieldName != null && !xFieldName.isEmpty()) ? xFieldName : enFieldName,
				(((enMsg != null) && (enMsg.length() > 0)) ? enMsg	: ""));
	}

	public GiAIUnresolvedRelationException getInstance(
		String enFieldName,
		String xFieldName,
		String methName,
		String enMsg,
		String xMsg)
	{
		super(String.format(Inz.s("giaicore.GiAIArgumentException.FldMsg"),
				enFieldName + (((methName != null) && !methName.isEmpty()) ? "." + methName + "()"	: ""),
				(((enMsg != null) && (enMsg.length() > 0)) ? enMsg : "")));
		this.localMessage = String.format(Inz.x("giaicore.GiAIArgumentException.FldMsg"),
				((xFieldName != null && !xFieldName.isEmpty()) ? xFieldName : enFieldName)	+ ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
				(((xMsg != null) && (xMsg.length() > 0)) ? xMsg : (enMsg != null && enMsg.length() > 0) ? enMsg : ""));
	}

	public GiAIUnresolvedRelationException getInstance(
		String enFieldName,
		String xFieldName,
		String methName,
		String enMsg,
		String xMsg,
		Throwable th)
	{
		super(String.format(Inz.s("giaicore.GiAIArgumentException.FldMsg"),
				enFieldName + (((methName != null) && !methName.isEmpty()) ? "." + methName + "()"	: ""),
				(((enMsg != null) && (enMsg.length() > 0)) ? enMsg : "")),
				th);
		this.localMessage = String.format(Inz.x("giaicore.GiAIArgumentException.FldMsg"),
				((xFieldName != null && !xFieldName.isEmpty()) ? xFieldName : enFieldName)	+ ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
				(((xMsg != null) && (xMsg.length() > 0)) ? xMsg : (enMsg != null && enMsg.length() > 0) ? enMsg : ""));
	}

	public GiAIUnresolvedRelationException getInstance(
		String enFieldName,
		String xFieldName,
		String methName,
		int argNo,
		String argName,
		String enMsg,
		String xMsg)
	{
		super(String.format(Inz.s("giaicore.GiAIArgumentException.FldArgMsg"),
				enFieldName + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
				argNo,
				argName,
				(((enMsg != null) && (enMsg.length() > 0)) ? enMsg : "")));
		this.localMessage = String.format(Inz.x("giaicore.GiAIArgumentException.FldArgMsg"),
				((xFieldName != null && !xFieldName.isEmpty()) ? xFieldName : enFieldName)	+ ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
				argNo,
				argName,
				(((xMsg != null) && (xMsg.length() > 0)) ? xMsg : (enMsg != null && enMsg.length() > 0) ? enMsg : ""));
	}

	public GiAIUnresolvedRelationException getInstance(
		String enFieldName,
		String xFieldName,
		String methName,
		int argNo,
		String argName,
		String enMsg,
		String xMsg,
		Throwable th)
	{
		super(String.format(Inz.s("giaicore.GiAIArgumentException.FldArgMsg"),
				enFieldName + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
				argNo,
				argName,
				(((enMsg != null) && (enMsg.length() > 0)) ? enMsg : "")),
				th);
		this.localMessage = String.format(Inz.x("giaicore.GiAIArgumentException.FldArgMsg"),
				((xFieldName != null && !xFieldName.isEmpty()) ? xFieldName : enFieldName)	+ ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
				argNo,
				argName,
				(((xMsg != null) && (xMsg.length() > 0)) ? xMsg : (enMsg != null && enMsg.length() > 0) ? enMsg : ""));
	}

	public GiAIUnresolvedRelationException getInstance()
	{
		super(String.format(Inz.s("giaicore.GiAIUnresolvedRelationException.default"), ""));
		this.localMessage = String.format(Inz.x("giaicore.GiAIUnresolvedRelationException.default"), "");
	}

	public GiAIUnresolvedRelationException getInstance(
		Class<?> throwingClass,
		String methName)
	{
		super(String.format(Inz.s("giaicore.GiAIUnresolvedRelationException.default"),
					throwingClass.getName() + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : "")));
		this.localMessage = String.format(Inz.x("giaicore.GiAIUnresolvedRelationException.default"),
					throwingClass.getName() + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""));
	}

	public GiAIUnresolvedRelationException getInstance(
		Class<?> throwingClass,
		String methName,
		Throwable th)
	{
		super(String.format(Inz.s("giaicore.GiAIUnresolvedRelationException.default"),
					throwingClass.getName() + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : "")),
					th);
		this.localMessage = String.format(Inz.x("giaicore.GiAIUnresolvedRelationException.default"),
					throwingClass.getName() + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""));
	}

	public GiAIUnresolvedRelationException getInstance(
		String enFieldName,
		String xFieldName,
		String methName,
		Throwable th)
	{
		super(String.format(Inz.s("giaicore.GiAIUnresolvedRelationException.default"),
				enFieldName + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : "")),
			th);
		this.localMessage = String.format(Inz.x("giaicore.GiAIUnresolvedRelationException.default"),
				((xFieldName != null && !xFieldName.isEmpty()) ? xFieldName : enFieldName) + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""));
	}

	public GiAIUnresolvedRelationException getInstance(
		Class<?> throwingClass,
		String methName,
		String enRelationType,
		String xRelationType,
		String enRelationName,
		String xRelationName,
		String enTargetName,
		String xTargetName,
		Object indexKey)
	{
		super((indexKey != null) ? String.format(Inz.s("giaicore.GiAIUnresolvedRelationException.fullkey"),//%1$s%2$s relation %3$s key %4%s referencing %5$s could not be resolved
					throwingClass.getName() + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
					enRelationType,
					enRelationName,
					indexKey.toString(),
					enTargetName)
				: String.format(Inz.s("giaicore.GiAIUnresolvedRelationException.fullnokey"),//%1$s%2$s relation %3$s referencing %4$s could not be resolved
					throwingClass.getName() + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
					enRelationType,
					enRelationName,
					enTargetName));
		this.localMessage = (indexKey != null) ? String.format(Inz.x("giaicore.GiAIUnresolvedRelationException.fullkey"),//%1$s%2$s relation %3$s key %4%s referencing %5$s could not be resolved
					throwingClass.getName() + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
					(xRelationType != null && !xRelationType.isEmpty()) ? xRelationType : enRelationType,
					(xRelationName != null && !xRelationName.isEmpty()) ? xRelationName : enRelationName,
					indexKey.toString(),
					(xTargetName != null && !xTargetName.isEmpty()) ? xTargetName : enTargetName)
				: String.format(Inz.x("giaicore.GiAIUnresolvedRelationException.fullnokey"),//%1$s%2$s relation %3$s referencing %4$s could not be resolved
					throwingClass.getName() + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
					(xRelationType != null && !xRelationType.isEmpty()) ? xRelationType : enRelationType,
					(xRelationName != null && !xRelationName.isEmpty()) ? xRelationName : enRelationName,
					(xTargetName != null && !xTargetName.isEmpty()) ? xTargetName : enTargetName);
		enRelnType = enRelationType;
		xRelnType = xRelationType;
		enRelnName = enRelationName;
		xRelnName = xRelationName;
		enRelnTarget = enTargetName;
		xRelnTarget = xTargetName;
		this.indexKey = indexKey;
	}

	public GiAIUnresolvedRelationException getInstance(
		Class<?> throwingClass,
		String methName,
		String enRelationType,
		String xRelationType,
		String enRelationName,
		String xRelationName,
		String enTargetName,
		String xTargetName,
		Object indexKey,
		Throwable th)
	{
		super((indexKey != null) ? String.format(Inz.s("giaicore.GiAIUnresolvedRelationException.fullkey"),//%1$s%2$s relation %3$s key %4%s referencing %5$s could not be resolved
					throwingClass.getName() + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
					enRelationType,
					enRelationName,
					indexKey.toString(),
					enTargetName)
				: String.format(Inz.s("giaicore.GiAIUnresolvedRelationException.fullnokey"),//%1$s%2$s relation %3$s referencing %4$s could not be resolved
					throwingClass.getName() + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
					enRelationType,
					enRelationName,
					enTargetName),
			th);
		this.localMessage = (indexKey != null) ? String.format(Inz.x("giaicore.GiAIUnresolvedRelationException.fullkey"),//%1$s%2$s relation %3$s key %4%s referencing %5$s could not be resolved
					throwingClass.getName() + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
					(xRelationType != null && !xRelationType.isEmpty()) ? xRelationType : enRelationType,
					(xRelationName != null && !xRelationName.isEmpty()) ? xRelationName : enRelationName,
					indexKey.toString(),
					(xTargetName != null && !xTargetName.isEmpty()) ? xTargetName : enTargetName)
				: String.format(Inz.x("giaicore.GiAIUnresolvedRelationException.fullnokey"),//%1$s%2$s relation %3$s referencing %4$s could not be resolved
					throwingClass.getName() + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
					(xRelationType != null && !xRelationType.isEmpty()) ? xRelationType : enRelationType,
					(xRelationName != null && !xRelationName.isEmpty()) ? xRelationName : enRelationName,
					(xTargetName != null && !xTargetName.isEmpty()) ? xTargetName : enTargetName);
		enRelnType = enRelationType;
		xRelnType = xRelationType;
		enRelnName = enRelationName;
		xRelnName = xRelationName;
		enRelnTarget = enTargetName;
		xRelnTarget = xTargetName;
		this.indexKey = indexKey;
	}

	public GiAIUnresolvedRelationException getInstance(
		String enFieldName,
		String xFieldName,
		String methName,
		String enRelationType,
		String xRelationType,
		String enRelationName,
		String xRelationName,
		String enTargetName,
		String xTargetName,
		Object indexKey)
	{
		super((indexKey != null) ? String.format(Inz.s("giaicore.GiAIUnresolvedRelationException.fullkey"),//%1$s%2$s relation %3$s key %4%s referencing %5$s could not be resolved
					enFieldName + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
					enRelationType,
					enRelationName,
					indexKey.toString(),
					enTargetName)
				: String.format(Inz.s("giaicore.GiAIUnresolvedRelationException.fullnokey"),//%1$s%2$s relation %3$s referencing %4$s could not be resolved
					enFieldName + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
					enRelationType,
					enRelationName,
					enTargetName));
		this.localMessage = (indexKey != null) ? String.format(Inz.x("giaicore.GiAIUnresolvedRelationException.fullkey"),//%1$s%2$s relation %3$s key %4%s referencing %5$s could not be resolved
					((xFieldName != null && !xFieldName.isEmpty()) ? xFieldName : enFieldName) + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
					(xRelationType != null && !xRelationType.isEmpty()) ? xRelationType : enRelationType,
					(xRelationName != null && !xRelationName.isEmpty()) ? xRelationName : enRelationName,
					indexKey.toString(),
					(xTargetName != null && !xTargetName.isEmpty()) ? xTargetName : enTargetName)
				: String.format(Inz.x("giaicore.GiAIUnresolvedRelationException.fullnokey"),//%1$s%2$s relation %3$s referencing %4$s could not be resolved
					((xFieldName != null && !xFieldName.isEmpty()) ? xFieldName : enFieldName) + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
					(xRelationType != null && !xRelationType.isEmpty()) ? xRelationType : enRelationType,
					(xRelationName != null && !xRelationName.isEmpty()) ? xRelationName : enRelationName,
					(xTargetName != null && !xTargetName.isEmpty()) ? xTargetName : enTargetName);
		enRelnType = enRelationType;
		xRelnType = xRelationType;
		enRelnName = enRelationName;
		xRelnName = xRelationName;
		enRelnTarget = enTargetName;
		xRelnTarget = xTargetName;
		this.indexKey = indexKey;
	}

	public GiAIUnresolvedRelationException getInstance(
		String enFieldName,
		String xFieldName,
		String methName,
		String enRelationType,
		String xRelationType,
		String enRelationName,
		String xRelationName,
		String enTargetName,
		String xTargetName,
		Object indexKey,
		Throwable th)
	{
		super((indexKey != null) ? String.format(Inz.s("giaicore.GiAIUnresolvedRelationException.fullkey"),//%1$s%2$s relation %3$s key %4%s referencing %5$s could not be resolved
					enFieldName + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
					enRelationType,
					enRelationName,
					indexKey.toString(),
					enTargetName)
				: String.format(Inz.s("giaicore.GiAIUnresolvedRelationException.fullnokey"),//%1$s%2$s relation %3$s referencing %4$s could not be resolved
					enFieldName + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
					enRelationType,
					enRelationName,
					enTargetName),
			th);
		this.localMessage = (indexKey != null) ? String.format(Inz.x("giaicore.GiAIUnresolvedRelationException.fullkey"),//%1$s%2$s relation %3$s key %4%s referencing %5$s could not be resolved
					((xFieldName != null && !xFieldName.isEmpty()) ? xFieldName : enFieldName) + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
					(xRelationType != null && !xRelationType.isEmpty()) ? xRelationType : enRelationType,
					(xRelationName != null && !xRelationName.isEmpty()) ? xRelationName : enRelationName,
					indexKey.toString(),
					(xTargetName != null && !xTargetName.isEmpty()) ? xTargetName : enTargetName)
				: String.format(Inz.x("giaicore.GiAIUnresolvedRelationException.fullnokey"),//%1$s%2$s relation %3$s referencing %4$s could not be resolved
					((xFieldName != null && !xFieldName.isEmpty()) ? xFieldName : enFieldName) + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
					(xRelationType != null && !xRelationType.isEmpty()) ? xRelationType : enRelationType,
					(xRelationName != null && !xRelationName.isEmpty()) ? xRelationName : enRelationName,
					(xTargetName != null && !xTargetName.isEmpty()) ? xTargetName : enTargetName);
		enRelnType = enRelationType;
		xRelnType = xRelationType;
		enRelnName = enRelationName;
		xRelnName = xRelationName;
		enRelnTarget = enTargetName;
		xRelnTarget = xTargetName;
		this.indexKey = indexKey;
	}

	public String getRelationType() {
		return(enRelnType);
	}
	
	public String getRelationName() {
		return(enRelnName);
	}
	
	public String getRelationTarget() {
		return(enRelnTarget);
	}

	public String getLocalizedRelationType() {
		return((xRelnType != null && !xRelnType.isEmpty()) ? xRelnType : enRelnType);
	}
	
	public String getLocalizedRelationName() {
		return((xRelnName != null && !xRelnName.isEmpty()) ? xRelnName : enRelnName);
	}
	
	public String getLocalizedRelationTarget() {
		return((xRelnTarget != null && !xRelnTarget.isEmpty()) ? xRelnTarget : enRelnTarget);
	}

	public Object getIndexKey() {
		return(indexKey);
	}
	
	@Override
	public String getLocalizedMessage() {
		if (localMessage != null) {
			return localMessage;
		}
		else {
			return getMessage();
		}
	}
}
