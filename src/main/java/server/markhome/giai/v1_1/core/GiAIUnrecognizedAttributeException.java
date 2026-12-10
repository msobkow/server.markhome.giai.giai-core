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
 * GiAIUnrecognizedAttributeException is primarily thrown by the manufacted XML parsers.
 */
public class GiAIUnrecognizedAttributeException extends GiAIInvalidStateException implements IGiAIUnrecognizedAttributeException {

	protected String localMessage = null;
	protected String locInfo = null;
	protected String attrName = null;

	public GiAIUnrecognizedAttributeException getInstance(
		String enMsg,
		String xMsg)
	{
		super(enMsg);
		this.localMessage = xMsg;
	}

	public GiAIUnrecognizedAttributeException getInstance(
		String enMsg,
		String xMsg,
		Throwable th)
	{
			super(enMsg, th);
			this.localMessage = xMsg;
	}

	// public GiAIUnrecognizedAttributeException getInstance(
	// 	Class<?> throwingClass,
	// 	String methName,
	// 	String enMsg,
	// 	String xMsg)
	// {
	// 	super(String.format(Inz.s("giaicore.GiAIArgumentException.TcmnMsg"),
	// 			throwingClass.getName()	+ ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
	// 			(((enMsg != null) && (enMsg.length() > 0)) ? enMsg : "")));
	// 	this.localMessage = String.format(Inz.x("giaicore.GiAIArgumentException.TcmnMsg"),
	// 			throwingClass.getName()	+ ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
	// 			(((xMsg != null) && (xMsg.length() > 0)) ? xMsg : (enMsg != null && enMsg.length() > 0) ? enMsg : ""));
	// }

	// public GiAIUnrecognizedAttributeException getInstance(
	// 	Class<?> throwingClass,
	// 	String methName,
	// 	String enMsg,
	// 	String xMsg,
	// 	Throwable th)
	// {
	// 	super(String.format(Inz.s("giaicore.GiAIArgumentException.TcmnMsg"),
	// 			throwingClass.getName()	+ ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
	// 			(((enMsg != null) && (enMsg.length() > 0)) ? enMsg : "")),
	// 			th);
	// 	this.localMessage = String.format(Inz.x("giaicore.GiAIArgumentException.TcmnMsg"),
	// 			throwingClass.getName()	+ ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
	// 			(((xMsg != null) && (xMsg.length() > 0)) ? xMsg : (enMsg != null && enMsg.length() > 0) ? enMsg : ""));
	// }

	public GiAIUnrecognizedAttributeException getInstance(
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

	public GiAIUnrecognizedAttributeException getInstance(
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

	// public GiAIUnrecognizedAttributeException getInstance(
	// 	String enFieldName,
	// 	String xFieldName,
	// 	String enMsg,
	// 	String xMsg)
	// {
	// 	super(String.format(Inz.s("giaicore.GiAIArgumentException.FldMsg"),
	// 			enFieldName,
	// 			(((enMsg != null) && (enMsg.length() > 0)) ? enMsg	: "")));
	// 	this.localMessage = String.format(Inz.x("giaicore.GiAIArgumentException.FldMsg"),
	// 			(xFieldName != null && !xFieldName.isEmpty()) ? xFieldName : enFieldName,
	// 			(((enMsg != null) && (enMsg.length() > 0)) ? enMsg	: ""));
	// }

	// public GiAIUnrecognizedAttributeException getInstance(
	// 	String enFieldName,
	// 	String xFieldName,
	// 	String methName,
	// 	String enMsg,
	// 	String xMsg)
	// {
	// 	super(String.format(Inz.s("giaicore.GiAIArgumentException.FldMsg"),
	// 			enFieldName + (((methName != null) && !methName.isEmpty()) ? "." + methName + "()"	: ""),
	// 			(((enMsg != null) && (enMsg.length() > 0)) ? enMsg : "")));
	// 	this.localMessage = String.format(Inz.x("giaicore.GiAIArgumentException.FldMsg"),
	// 			((xFieldName != null && !xFieldName.isEmpty()) ? xFieldName : enFieldName)	+ ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
	// 			(((xMsg != null) && (xMsg.length() > 0)) ? xMsg : (enMsg != null && enMsg.length() > 0) ? enMsg : ""));
	// }

	// public GiAIUnrecognizedAttributeException getInstance(
	// 	String enFieldName,
	// 	String xFieldName,
	// 	String methName,
	// 	String enMsg,
	// 	String xMsg,
	// 	Throwable th)
	// {
	// 	super(String.format(Inz.s("giaicore.GiAIArgumentException.FldMsg"),
	// 			enFieldName + (((methName != null) && !methName.isEmpty()) ? "." + methName + "()"	: ""),
	// 			(((enMsg != null) && (enMsg.length() > 0)) ? enMsg : "")),
	// 			th);
	// 	this.localMessage = String.format(Inz.x("giaicore.GiAIArgumentException.FldMsg"),
	// 			((xFieldName != null && !xFieldName.isEmpty()) ? xFieldName : enFieldName)	+ ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
	// 			(((xMsg != null) && (xMsg.length() > 0)) ? xMsg : (enMsg != null && enMsg.length() > 0) ? enMsg : ""));
	// }

	public GiAIUnrecognizedAttributeException getInstance(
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

	public GiAIUnrecognizedAttributeException getInstance(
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

	public GiAIUnrecognizedAttributeException getInstance()
	{
		super(String.format(Inz.s("giaicore.GiAIUnrecognizedAttributeException.default"),
				"").trim());
		this.localMessage = String.format(Inz.x("giaicore.GiAIUnrecognizedAttributeException.default"),
				"").trim();
	}

	public GiAIUnrecognizedAttributeException getInstance(
		Class<?> throwingClass,
		String methName)
	{
		super(String.format(Inz.s("giaicore.GiAIUnrecognizedAttributeException.default"),
				throwingClass.getName() + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : "")));
		this.localMessage = String.format(Inz.x("giaicore.GiAIUnrecognizedAttributeException.default"),
				throwingClass.getName() + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""));
	}

	public GiAIUnrecognizedAttributeException getInstance(
		Class<?> throwingClass,
		String methName,
		String locInfo,
		String attrName)
	{
		super((locInfo != null && !locInfo.isEmpty()) ?
					((attrName != null && attrName.length() > 0) ? String.format(Inz.s("giaicore.GiAIUnrecognizedAttributeException.locattr"),
							throwingClass.getName() + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
							locInfo,
							attrName)
					: String.format(Inz.s("giaicore.GiAIUnrecognizedAttributeException.loc"),
							throwingClass.getName() + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
							locInfo))
				: ((attrName != null && attrName.length() > 0) ? String.format(Inz.s("giaicore.GiAIUnrecognizedAttributeException.attr"),
							throwingClass.getName() + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
							attrName)
					: String.format(Inz.s("giaicore.GiAIUnrecognizedAttributeException.default"),
							throwingClass.getName() + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""))));
		this.localMessage = (locInfo != null && !locInfo.isEmpty()) ?
					((attrName != null && attrName.length() > 0) ? String.format(Inz.x("giaicore.GiAIUnrecognizedAttributeException.locattr"),
							throwingClass.getName() + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
							locInfo,
							attrName)
					: String.format(Inz.x("giaicore.GiAIUnrecognizedAttributeException.loc"),
							throwingClass.getName() + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
							locInfo))
				: ((attrName != null && attrName.length() > 0) ? String.format(Inz.x("giaicore.GiAIUnrecognizedAttributeException.attr"),
							throwingClass.getName() + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
							attrName)
					: String.format(Inz.x("giaicore.GiAIUnrecognizedAttributeException.default"),
							throwingClass.getName() + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : "")));
		this.locInfo = locInfo;
		this.attrName = attrName;
	}

	public GiAIUnrecognizedAttributeException getInstance(
		Class<?> throwingClass,
		String methName,
		String locInfo,
		String attrName,
		Throwable th)
	{
		super((locInfo != null && !locInfo.isEmpty()) ?
					((attrName != null && attrName.length() > 0) ? String.format(Inz.s("giaicore.GiAIUnrecognizedAttributeException.locattr"),
							throwingClass.getName() + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
							locInfo,
							attrName)
					: String.format(Inz.s("giaicore.GiAIUnrecognizedAttributeException.loc"),
							throwingClass.getName() + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
							locInfo))
				: ((attrName != null && attrName.length() > 0) ? String.format(Inz.s("giaicore.GiAIUnrecognizedAttributeException.attr"),
							throwingClass.getName() + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
							attrName)
					: String.format(Inz.s("giaicore.GiAIUnrecognizedAttributeException.default"),
							throwingClass.getName() + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""))),
			th);
		this.localMessage = (locInfo != null && !locInfo.isEmpty()) ?
					((attrName != null && attrName.length() > 0) ? String.format(Inz.x("giaicore.GiAIUnrecognizedAttributeException.locattr"),
							throwingClass.getName() + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
							locInfo,
							attrName)
					: String.format(Inz.x("giaicore.GiAIUnrecognizedAttributeException.loc"),
							throwingClass.getName() + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
							locInfo))
				: ((attrName != null && attrName.length() > 0) ? String.format(Inz.x("giaicore.GiAIUnrecognizedAttributeException.attr"),
							throwingClass.getName() + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
							attrName)
					: String.format(Inz.x("giaicore.GiAIUnrecognizedAttributeException.default"),
							throwingClass.getName() + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : "")));
		this.locInfo = locInfo;
		this.attrName = attrName;
	}



	public GiAIUnrecognizedAttributeException getInstance(
		String enFieldName,
		String xFieldName,
		String methName)
	{
		super(String.format(Inz.s("giaicore.GiAIUnrecognizedAttributeException.default"),
				enFieldName + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : "")));
		this.localMessage = String.format(Inz.x("giaicore.GiAIUnrecognizedAttributeException.default"),
				((xFieldName != null && !xFieldName.isEmpty()) ? xFieldName : enFieldName) + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""));
	}

	public GiAIUnrecognizedAttributeException getInstance(
		String enFieldName,
		String xFieldName,
		String methName,
		String locInfo,
		String attrName)
	{
		super((locInfo != null && !locInfo.isEmpty()) ?
					((attrName != null && attrName.length() > 0) ? String.format(Inz.s("giaicore.GiAIUnrecognizedAttributeException.locattr"),
							(enFieldName + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : "")),
							locInfo,
							attrName)
					: String.format(Inz.s("giaicore.GiAIUnrecognizedAttributeException.loc"),
							(enFieldName + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : "")),
							locInfo))
				: ((attrName != null && attrName.length() > 0) ? String.format(Inz.s("giaicore.GiAIUnrecognizedAttributeException.attr"),
							(enFieldName + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : "")),
							attrName)
					: String.format(Inz.s("giaicore.GiAIUnrecognizedAttributeException.default"),
							(enFieldName + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : "")))));
		this.localMessage = (locInfo != null && !locInfo.isEmpty()) ?
					((attrName != null && attrName.length() > 0) ? String.format(Inz.x("giaicore.GiAIUnrecognizedAttributeException.locattr"),
							(((xFieldName != null && !xFieldName.isEmpty()) ? xFieldName : enFieldName) + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : "")),
							locInfo,
							attrName)
					: String.format(Inz.x("giaicore.GiAIUnrecognizedAttributeException.loc"),
							(((xFieldName != null && !xFieldName.isEmpty()) ? xFieldName : enFieldName) + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : "")),
							locInfo))
				: ((attrName != null && attrName.length() > 0) ? String.format(Inz.x("giaicore.GiAIUnrecognizedAttributeException.attr"),
							((xFieldName != null && !xFieldName.isEmpty()) ? xFieldName : enFieldName) + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
							attrName)
					: String.format(Inz.x("giaicore.GiAIUnrecognizedAttributeException.default"),
							((xFieldName != null && !xFieldName.isEmpty()) ? xFieldName : enFieldName) + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : "")));
		this.locInfo = locInfo;
		this.attrName = attrName;
	}

	public GiAIUnrecognizedAttributeException getInstance(
		String enFieldName,
		String xFieldName,
		String methName,
		String locInfo,
		String attrName,
		Throwable th)
	{
		super((locInfo != null && !locInfo.isEmpty()) ?
					((attrName != null && attrName.length() > 0) ? String.format(Inz.s("giaicore.GiAIUnrecognizedAttributeException.locattr"),
							enFieldName + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
							locInfo,
							attrName)
					: String.format(Inz.s("giaicore.GiAIUnrecognizedAttributeException.loc"),
							enFieldName + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
							locInfo))
				: ((attrName != null && attrName.length() > 0) ? String.format(Inz.s("giaicore.GiAIUnrecognizedAttributeException.attr"),
							enFieldName + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
							attrName)
					: String.format(Inz.s("giaicore.GiAIUnrecognizedAttributeException.default"),
							enFieldName + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""))),
			th);
		this.localMessage = (locInfo != null && !locInfo.isEmpty()) ?
					((attrName != null && attrName.length() > 0) ? String.format(Inz.x("giaicore.GiAIUnrecognizedAttributeException.locattr"),
							((xFieldName != null && !xFieldName.isEmpty()) ? xFieldName : enFieldName) + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
							locInfo,
							attrName)
					: String.format(Inz.x("giaicore.GiAIUnrecognizedAttributeException.loc"),
							((xFieldName != null && !xFieldName.isEmpty()) ? xFieldName : enFieldName) + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
							locInfo))
				: ((attrName != null && attrName.length() > 0) ? String.format(Inz.x("giaicore.GiAIUnrecognizedAttributeException.attr"),
							((xFieldName != null && !xFieldName.isEmpty()) ? xFieldName : enFieldName) + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : ""),
							attrName)
					: String.format(Inz.x("giaicore.GiAIUnrecognizedAttributeException.default"),
							((xFieldName != null && !xFieldName.isEmpty()) ? xFieldName : enFieldName) + ((methName != null && !methName.isEmpty()) ? ("." + methName + "()") : "")));
		this.locInfo = locInfo;
		this.attrName = attrName;
	}


	public String getLocInfo() {
		return locInfo;
	}

	public String getAttrName() {
		return attrName;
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
