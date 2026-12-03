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
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured, or if
 *	you violate International or Canadian Legal Restrictions on Software Development and Depoloyment.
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
import org.teavm.jso.JSExportClasses;
import org.teavm.jso.JSObject;
import org.teavm.jso.JSProperty;

import java.math.*;
import java.time.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;

@JSExportClasses({
	server.markhome.giai.v1_1.core.GiAIAnyObj.class,
	server.markhome.giai.v1_1.core.GiAIArgumentException.class,
	server.markhome.giai.v1_1.core.GiAIArgumentOverflowException.class,
	server.markhome.giai.v1_1.core.GiAIArgumentRangeException.class,
	server.markhome.giai.v1_1.core.GiAIArgumentUnderflowException.class,
	server.markhome.giai.v1_1.core.GiAIBigDecimalUtil.class,
	server.markhome.giai.v1_1.core.GiAICachedMessageLog.class,
	server.markhome.giai.v1_1.core.GiAICannotDeleteNewInstanceException.class,
	server.markhome.giai.v1_1.core.GiAICannotMoveEditedObjectException.class,
	server.markhome.giai.v1_1.core.GiAICollisionDetectedException.class,
	server.markhome.giai.v1_1.core.GiAIConsoleMessageLog.class,
	server.markhome.giai.v1_1.core.GiAIDataNotFoundException.class,
	server.markhome.giai.v1_1.core.GiAIDbException.class,
	server.markhome.giai.v1_1.core.GiAIDependentsDetectedException.class,
	server.markhome.giai.v1_1.core.GiAIEditAlreadyOpenException.class,
	server.markhome.giai.v1_1.core.GiAIEmptyArgumentException.class,
	server.markhome.giai.v1_1.core.GiAIFireOnInstanceOf.class,
	server.markhome.giai.v1_1.core.GiAIFiringList.class,
	server.markhome.giai.v1_1.core.GiAIHostAddr.class,
	server.markhome.giai.v1_1.core.GiAIInvalidArgumentException.class,
	server.markhome.giai.v1_1.core.GiAIInvalidStateException.class,
	server.markhome.giai.v1_1.core.GiAIMd5KeyHash.class,
	server.markhome.giai.v1_1.core.GiAISha224KeyHash.class,
	server.markhome.giai.v1_1.core.GiAISha256KeyHash256.class,
	server.markhome.giai.v1_1.core.GiAISha384KeyHash384.class,
	server.markhome.giai.v1_1.core.GiAISha512KeyHash512.class,
	server.markhome.giai.v1_1.core.GiAISha3224KeyHash.class,
	server.markhome.giai.v1_1.core.GiAISha3256KeyHash256.class,
	server.markhome.giai.v1_1.core.GiAISha3384KeyHash384.class,
	server.markhome.giai.v1_1.core.GiAISha3512KeyHash512.class,
	server.markhome.giai.v1_1.core.GiAIKeyHashBase.class,
	server.markhome.giai.v1_1.core.GiAIKeyHashUtil.class,
	server.markhome.giai.v1_1.core.GiAILibEntry.class,
	server.markhome.giai.v1_1.core.GiAIMtReference.class,
	server.markhome.giai.v1_1.core.GiAIMustOverrideException.class,
	server.markhome.giai.v1_1.core.GiAINotImplementedYetException.class,
	server.markhome.giai.v1_1.core.GiAINotSupportedException.class,
	server.markhome.giai.v1_1.core.GiAINullArgumentException.class,
	server.markhome.giai.v1_1.core.GiAIOptMd5KeyHash.class,
	server.markhome.giai.v1_1.core.GiAIOptSha224KeyHash.class,
	server.markhome.giai.v1_1.core.GiAIOptSha256KeyHash256.class,
	server.markhome.giai.v1_1.core.GiAIOptSha384KeyHash384.class,
	server.markhome.giai.v1_1.core.GiAIOptSha512KeyHash512.class,
	server.markhome.giai.v1_1.core.GiAIOptSha3224KeyHash.class,
	server.markhome.giai.v1_1.core.GiAIOptSha3256KeyHash256.class,
	server.markhome.giai.v1_1.core.GiAIOptSha3384KeyHash384.class,
	server.markhome.giai.v1_1.core.GiAIOptSha3512KeyHash512.class,
	server.markhome.giai.v1_1.core.GiAIPermissionDeniedException.class,
	server.markhome.giai.v1_1.core.GiAIPrimaryKeyNotNewException.class,
	server.markhome.giai.v1_1.core.GiAIRelationType.class,
	server.markhome.giai.v1_1.core.GiAIReqMd5KeyHash.class,
	server.markhome.giai.v1_1.core.GiAIReqSha224KeyHash.class,
	server.markhome.giai.v1_1.core.GiAIReqSha256KeyHash256.class,
	server.markhome.giai.v1_1.core.GiAIReqSha384KeyHash384.class,
	server.markhome.giai.v1_1.core.GiAIReqSha512KeyHash512.class,
	server.markhome.giai.v1_1.core.GiAIReqSha3224KeyHash.class,
	server.markhome.giai.v1_1.core.GiAIReqSha3256KeyHash256.class,
	server.markhome.giai.v1_1.core.GiAIReqSha3384KeyHash384.class,
	server.markhome.giai.v1_1.core.GiAIReqSha3512KeyHash512.class,
	server.markhome.giai.v1_1.core.GiAIRuntimeException.class,
	server.markhome.giai.v1_1.core.GiAIStaleCacheDetectedException.class,
	server.markhome.giai.v1_1.core.GiAIUniqueIndexViolationException.class,
	server.markhome.giai.v1_1.core.GiAIUnrecognizedAttributeException.class,
	server.markhome.giai.v1_1.core.GiAIUnresolvedRelationException.class,
	server.markhome.giai.v1_1.core.GiAIUnsupportedClassException.class,
	server.markhome.giai.v1_1.core.GiAIUsageException.class,
	server.markhome.giai.v1_1.core.GiAIUuid6.class,
	server.markhome.giai.v1_1.core.GiAIXmlCoreContextFactory.class,
	server.markhome.giai.v1_1.core.GiAIXmlCoreContext.class,
	server.markhome.giai.v1_1.core.GiAIXmlCoreElementHandler.class,
	server.markhome.giai.v1_1.core.GiAIXmlCoreIso8859Encoder.class,
	server.markhome.giai.v1_1.core.GiAIXmlCoreParser.class,
	server.markhome.giai.v1_1.core.GiAIXmlCoreSaxParser.class,
	server.markhome.giai.v1_1.core.GiAIXmlFormatter.class,
	server.markhome.giai.v1_1.core.IGiAIAnyObj.class,
	server.markhome.giai.v1_1.core.IGiAIArgumentException.class,
	server.markhome.giai.v1_1.core.IGiAIArgumentOverflowException.class,
	server.markhome.giai.v1_1.core.IGiAIArgumentRangeException.class,
	server.markhome.giai.v1_1.core.IGiAIArgumentUnderflowException.class,
	server.markhome.giai.v1_1.core.IGiAIBigDecimalUtil.class,
	server.markhome.giai.v1_1.core.IGiAICachedMessageLog.class,
	server.markhome.giai.v1_1.core.IGiAICannotDeleteNewInstanceException.class,
	server.markhome.giai.v1_1.core.IGiAICannotMoveEditedObjectException.class,
	server.markhome.giai.v1_1.core.IGiAICollisionDetectedException.class,
	server.markhome.giai.v1_1.core.IGiAIConsoleMessageLog.class,
	server.markhome.giai.v1_1.core.IGiAIDataNotFoundException.class,
	server.markhome.giai.v1_1.core.IGiAIDbException.class,
	server.markhome.giai.v1_1.core.IGiAIDbUtil.class,
	server.markhome.giai.v1_1.core.IGiAIDependentsDetectedException.class,
	server.markhome.giai.v1_1.core.IGiAIEditAlreadyOpenException.class,
	server.markhome.giai.v1_1.core.IGiAIEmptyArgumentException.class,
	server.markhome.giai.v1_1.core.IGiAIFireOnInstanceOf.class,
	server.markhome.giai.v1_1.core.IGiAIFiringList.class,
	server.markhome.giai.v1_1.core.IGiAIHostAddr.class,
	server.markhome.giai.v1_1.core.IGiAIInvalidArgumentException.class,
	server.markhome.giai.v1_1.core.IGiAIInvalidStateException.class,
	server.markhome.giai.v1_1.core.IGiAIKeyHashBase.class,
	server.markhome.giai.v1_1.core.IGiAILibEntry.class,
	server.markhome.giai.v1_1.core.IGiAIMd5KeyHash.class,
	server.markhome.giai.v1_1.core.IGiAIMessageLog.class,
	server.markhome.giai.v1_1.core.IGiAIMtBooleanArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtBoolean.class,
	server.markhome.giai.v1_1.core.IGiAIMtBooleanVArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtByteArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtByte.class,
	server.markhome.giai.v1_1.core.IGiAIMtByteVArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtConfidence16Array.class,
	server.markhome.giai.v1_1.core.IGiAIMtConfidence16.class,
	server.markhome.giai.v1_1.core.IGiAIMtConfidence16VArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtConfidence32Array.class,
	server.markhome.giai.v1_1.core.IGiAIMtConfidence32.class,
	server.markhome.giai.v1_1.core.IGiAIMtConfidence32VArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtConfidence64Array.class,
	server.markhome.giai.v1_1.core.IGiAIMtConfidence64.class,
	server.markhome.giai.v1_1.core.IGiAIMtConfidence64VArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtConfidence8Array.class,
	server.markhome.giai.v1_1.core.IGiAIMtConfidence8.class,
	server.markhome.giai.v1_1.core.IGiAIMtConfidence8VArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtDoubleArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtDouble.class,
	server.markhome.giai.v1_1.core.IGiAIMtDoubleVArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtFloatArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtFloat.class,
	server.markhome.giai.v1_1.core.IGiAIMtFloatVArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtHostAddrArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtHostAddr.class,
	server.markhome.giai.v1_1.core.IGiAIMtHostAddrVArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtInt16Array.class,
	server.markhome.giai.v1_1.core.IGiAIMtInt16.class,
	server.markhome.giai.v1_1.core.IGiAIMtInt16VArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtInt32Array.class,
	server.markhome.giai.v1_1.core.IGiAIMtInt32.class,
	server.markhome.giai.v1_1.core.IGiAIMtInt32VArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtInt64Array.class,
	server.markhome.giai.v1_1.core.IGiAIMtInt64.class,
	server.markhome.giai.v1_1.core.IGiAIMtInt64VArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtInt8Array.class,
	server.markhome.giai.v1_1.core.IGiAIMtInt8.class,
	server.markhome.giai.v1_1.core.IGiAIMtInt8VArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtLocalDateArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtLocalDate.class,
	server.markhome.giai.v1_1.core.IGiAIMtLocalDateVArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtLocalTimeArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtLocalTime.class,
	server.markhome.giai.v1_1.core.IGiAIMtLocalTimestampArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtLocalTimestamp.class,
	server.markhome.giai.v1_1.core.IGiAIMtLocalTimestampVArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtLocalTimeVArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtMd5KeyHashArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtMd5KeyHash.class,
	server.markhome.giai.v1_1.core.IGiAIMtMd5KeyHashVArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtNmTokenArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtNmToken.class,
	server.markhome.giai.v1_1.core.IGiAIMtNmTokensArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtNmTokens.class,
	server.markhome.giai.v1_1.core.IGiAIMtNmTokensVArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtNmTokenVArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtReference.class,
	server.markhome.giai.v1_1.core.IGiAIMtResourceArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtResourceBundleArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtResourceBundle.class,
	server.markhome.giai.v1_1.core.IGiAIMtResourceBundleVArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtResource.class,
	server.markhome.giai.v1_1.core.IGiAIMtResourceVArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtSha224KeyHashArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtSha224KeyHash.class,
	server.markhome.giai.v1_1.core.IGiAIMtSha224KeyHashVArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtSha256KeyHashArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtSha256KeyHash.class,
	server.markhome.giai.v1_1.core.IGiAIMtSha256KeyHashVArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtSha3224KeyHashArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtSha3224KeyHash.class,
	server.markhome.giai.v1_1.core.IGiAIMtSha3224KeyHashVArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtSha3256KeyHashArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtSha3256KeyHash.class,
	server.markhome.giai.v1_1.core.IGiAIMtSha3256KeyHashVArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtSha3384KeyHashArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtSha3384KeyHash.class,
	server.markhome.giai.v1_1.core.IGiAIMtSha3384KeyHashVArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtSha3512KeyHashArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtSha3512KeyHash.class,
	server.markhome.giai.v1_1.core.IGiAIMtSha3512KeyHashVArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtSha384KeyHashArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtSha384KeyHash.class,
	server.markhome.giai.v1_1.core.IGiAIMtSha384KeyHashVArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtSha512KeyHashArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtSha512KeyHash.class,
	server.markhome.giai.v1_1.core.IGiAIMtSha512KeyHashVArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtStringArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtString.class,
	server.markhome.giai.v1_1.core.IGiAIMtStringVArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtTokenArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtToken.class,
	server.markhome.giai.v1_1.core.IGiAIMtTokensArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtTokens.class,
	server.markhome.giai.v1_1.core.IGiAIMtTokensVArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtTokenVArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtTriStateArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtTriState.class,
	server.markhome.giai.v1_1.core.IGiAIMtTriStateVArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtUInt16Array.class,
	server.markhome.giai.v1_1.core.IGiAIMtUInt16.class,
	server.markhome.giai.v1_1.core.IGiAIMtUInt16VArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtUInt32Array.class,
	server.markhome.giai.v1_1.core.IGiAIMtUInt32.class,
	server.markhome.giai.v1_1.core.IGiAIMtUInt32VArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtUInt64Array.class,
	server.markhome.giai.v1_1.core.IGiAIMtUInt64.class,
	server.markhome.giai.v1_1.core.IGiAIMtUInt64VArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtUInt8Array.class,
	server.markhome.giai.v1_1.core.IGiAIMtUInt8.class,
	server.markhome.giai.v1_1.core.IGiAIMtUInt8VArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtUrlArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtUrl.class,
	server.markhome.giai.v1_1.core.IGiAIMtUrlVArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtUtf16StringArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtUtf16String.class,
	server.markhome.giai.v1_1.core.IGiAIMtUtf16StringVArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtUtf32StringArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtUtf32String.class,
	server.markhome.giai.v1_1.core.IGiAIMtUtf32StringVArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtUtf8StringArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtUtf8String.class,
	server.markhome.giai.v1_1.core.IGiAIMtUtf8StringVArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtUuid6Array.class,
	server.markhome.giai.v1_1.core.IGiAIMtUuid6.class,
	server.markhome.giai.v1_1.core.IGiAIMtUuid6VArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtUuidArray.class,
	server.markhome.giai.v1_1.core.IGiAIMtUuid.class,
	server.markhome.giai.v1_1.core.IGiAIMtUuidVArray.class,
	server.markhome.giai.v1_1.core.IGiAIMustOverrideException.class,
	server.markhome.giai.v1_1.core.IGiAINotImplementedYetException.class,
	server.markhome.giai.v1_1.core.IGiAINotSupportedException.class,
	server.markhome.giai.v1_1.core.IGiAINullArgumentException.class,
	server.markhome.giai.v1_1.core.IGiAIOptional.class,
	server.markhome.giai.v1_1.core.IGiAIPermissionDeniedException.class,
	server.markhome.giai.v1_1.core.IGiAIPrimaryKeyNotNewException.class,
	server.markhome.giai.v1_1.core.IGiAIRelationType.class,
	server.markhome.giai.v1_1.core.IGiAIRequired.class,
	server.markhome.giai.v1_1.core.IGiAIRuntimeException.class,
	server.markhome.giai.v1_1.core.IGiAISha224KeyHash.class,
	server.markhome.giai.v1_1.core.IGiAISha256KeyHash.class,
	server.markhome.giai.v1_1.core.IGiAISha3224KeyHash.class,
	server.markhome.giai.v1_1.core.IGiAISha3256KeyHash.class,
	server.markhome.giai.v1_1.core.IGiAISha3384KeyHash.class,
	server.markhome.giai.v1_1.core.IGiAISha3512KeyHash.class,
	server.markhome.giai.v1_1.core.IGiAISha384KeyHash.class,
	server.markhome.giai.v1_1.core.IGiAISha512KeyHash.class,
	server.markhome.giai.v1_1.core.IGiAIStaleCacheDetectedException.class,
	server.markhome.giai.v1_1.core.IGiAIUniqueIndexViolationException.class,
	server.markhome.giai.v1_1.core.IGiAIUnrecognizedAttributeException.class,
	server.markhome.giai.v1_1.core.IGiAIUnresolvedRelationException.class,
	server.markhome.giai.v1_1.core.IGiAIUnsupportedClassException.class,
	server.markhome.giai.v1_1.core.IGiAIUsageException.class,
	server.markhome.giai.v1_1.core.IGiAIUuid6.class,
	server.markhome.giai.v1_1.core.IGiAIXmlCoreContextFactory.class,
	server.markhome.giai.v1_1.core.IGiAIXmlCoreContext.class,
	server.markhome.giai.v1_1.core.IGiAIXmlCoreElementHandler.class,
	server.markhome.giai.v1_1.core.IGiAIXmlCoreIso8859Encoder.class,
	server.markhome.giai.v1_1.core.IGiAIXmlCoreParser.class,
	server.markhome.giai.v1_1.core.IGiAIXmlCoreSaxParser.class,
	server.markhome.giai.v1_1.core.IGiAIXmlFormatter.class })
public final class GiAILibEntry implements IGiAILibEntry {

	/**
	 *	The public resource name for the parent library.
	 *
	 *	Implementations should define a public static final constant string prefixed by the uppercase library name matching the following signature:
	 *
	 *	<tt>public static final String GiAI_LIB_PARENT_NAME = "server.markhome";</tt>
	 */
	public static final String GiAI_LIB_PARENT_NAME = "server.markhome";

	/**
	 *	The parent resource name for this library.
	 *
	 *	Implementations should define a public static final constant string prefixed by the uppercase library name matching the following signature:
	 *
	 *	<tt>public static final String GiAI_LIB_PARENT_VERSION = "1.1.42-alpha20-202611290000";</tt>
	 */
	public static final String GiAI_LIB_PARENT_VERSION = "1.1.42-alpha20-202611290000";

	/**
	 *	The public resource name for this library.
	 *
	 *	Implementations should define a public static final constant string prefixed by the uppercase library name matching the following signature:
	 *
	 *	<tt>public static final String GiAI_LIB_NAME = GiAI_LIB_PARENT_NAME + ".giai";</tt>
	 */
	public static final String GiAI_LIB_NAME = GiAI_LIB_PARENT_NAME + ".giai";

	/**
	 *	The public version string for this library.
	 *
	 *	Implementations should define a public static final constant string prefixed by the uppercase library name matching the following signature:
	 *
	 *	<tt>public static final String GiAI_LIB_VERSION = GiAI_LIB_PARENT_VERSION;</tt>
	 */
	public static final String GiAI_LIB_VERSION = GiAI_LIB_PARENT_VERSION;

	/**
	 *	Implementations must be a singleton, returning the same instance over and over after initialization. How this is achieved may vary.
	 *
	 *	<tt>protected final static singleton = new AtomicReference<GiAILibEntry>(null);</tt>
	 */
	protected final static AtomicReference<GiAILibEntry> singleton = new AtomicReference<GiAILibEntry>(null);

	/**
	 *	Default constructor is protected so that only a singleton can be created.
	 *
	 *	<tt>protected GiAILibEntry { }</tt>
	 */
	@JSExport
	protected GiAILibEntry() { }

	/**
	 *	Get the singleton.
	 *
	 *	Implementations should define a public static final method with the following signature, using the uppercase package name before "GiAI" as appropriate.
	 *
	 *	<tt>public final static GiAILibEntry getGiAILibEntrySingleton()</tt>
	 *
	 *	@return Return the library singleton. Always returns the same instance after the first invocation unless reset(true) is invoked.
	 */
	@JSExport
	public final static GiAILibEntry getGiAILibEntrySingleton() {
		GiAILibEntry retval = singleton.get();
		if(retval == null) {
			retval = new GiAILibEntry();
			singleton.compareAndSet(null, retval);
			retval = singleton.get();
		}
		return(retval);
	}

	/**
	 *	Get an instance. Because this is a singleton, getInstance() always returns null, as it just invokes GiAILibEntry() under the hood.
	 *
	 *	Implementations should define a public static final method with the following signature, using the uppercase package name before "GiAI" as appropriate.
	 *
	 *	<tt>public final static GiAILibEntry getGiAILibEntryInstance()</tt>
	 *
	 *	@return The instance, if any. Always returns null.
	 */
	@JSExport
	public static GiAILibEntry getGiAILibEntryInstance() { return(null); }

	/**
	 *	Reset the singleton and any data caches after an application reload or other package or executable reloading event.
	 *
	 *	Implementations should define a public static final method with the following signature, using the uppercase package name before "GiAI" as appropriate.
	 *
	 *	<tt>public static boolean execGiAILibEntryGiAIReset(boolean yesReally)</tt>
	 *
	 *	@param	yesReally Are you sure you want to reset the value?
	 */
	@JSExport
	public static boolean execGiAILibEntryGiAIReset(boolean yesReally) {
		GiAILibEntry sgl = singleton.get();
		boolean retval;
		if (sgl == null || yesReally) {
			retval = false;

			if (yesReally && sgl != null) {
				singleton.compareAndSet(sgl, null);
			}

			sgl = getGiAILibEntrySingleton();
			assert sgl != null: "Singleton must not be null after initialization";

			retval = true;
		}
		else {
			retval = false;
		}
		return (retval);
	}

	/**
	 *	Get an instance, if possible.  Invokes getGiAILibEntryInstance() under the hood.
	 *
	 *	@return Return an instance if dynamically allocated, otherwise null. Because this is a singleton, null will always be returned.
	 */
	@JSExport
	public GiAILibEntry getInstance() { return(getGiAILibEntryInstance()); }

	/**
	 *	Get the singleton instance, if any. Invokes getGiAILibEntrySingleton() under the hood.
	 *
	 *	@return Return the library singleton, if any. Always returns the same value after the first invocation unless reset(true) is invoked.
	 */
	@JSExport
	public GiAILibEntry getSingleton() { return(getGiAILibEntrySingleton()); }

	/**
	 *	Reset the singleton and any other data caches after an application reload or other package or executable reloading event.
	 *
	 *	Invokes libReset(false) under the hood.
	 *
	 *	@return True if the library was reinitialized, false if the code detected that the library has not been used since the last reinitialization.
	 */
	@JSExport
	public boolean libReset() { return libReset(false); }

	/**
	 *	Reset the singleton and any other data caches after an application reload or other package or executable reloading event.
	 *
	 *	Invokes execGiAILibEntryReset(false) under the hood.
	 *
	 *	@return True if the library was reinitialized, false if the code detected that the library has not been used since the last reinitialization.
	 */
	@JSExport
	public boolean libReset(boolean yesReally) { return execGiAILibEntryGiAIReset(yesReally); }

	/**
	 *	Reset the singleton and any data caches after an application reload or other package or executable reloading event.
	 *
	 *	@param	yesReally Are you sure you want to reset the value?
	 *
	 *	@return	True if the singleton was reset, false if the singleton was set and yesReally was false.
	 */
	@JSExport
	public boolean resetGiAI(boolean yesReally) { return execGiAILibEntryGiAIReset(yesReally); }

	/**
	 *	Reset the singleton and any data caches after an application reload or other package or executable reloading event.
	 *
	 *	@return	True if the value was reset, false if the singleton was already initialized.
	 */
	@JSExport
	public boolean resetGiAI() { return(resetGiAI(false)); }

	/**
	 *	Get the parent's public resource name of this library or package, used in searches to resolve the package for runtimes or compilation and test.
	 *
	 *	@return The parent's public resource name used for named resource resolution.
	 */
	@JSExport
	public String getParentGiAIName() { return(GiAI_LIB_PARENT_NAME); }

	/**
	 *	Get name public resource name of this library or package, used in searches to resolve the package for runtimes or compilation and test.
	 *
	 *	@return The name of this package used for public naming resolution.
	 */
	@JSExport
	public String getParentGiAIVersion() { return(GiAI_LIB_PARENT_VERSION); }

	/**
	 *	Get the public resource name of this library or package, used in searches to resolve the package for runtimes or compilation and test.
	 *
	 *	@return The name of this package used for public naming resolution.
	 */
	@JSExport
	public String getGiAIName() { return(GiAI_LIB_NAME); }

	/**
	 *	Get the public resource name of this library or package, used in searches to resolve the package for runtimes or compilation and test.
	 *
	 *	@return The name of this package used for public naming resolution.
	 */
	@JSExport
	public String getGiAIVersion() { return(GiAI_LIB_VERSION); }

	/**
	 *	The default main does nothing.
	 *
	 *	<tt>public static void main(int argc, String[] argv) { return 0; }</tt>
	 */
	@JSExport
	public static void main(int argc, String[] argv) { }

	/**
	 *	The default main does nothing.
	 *
	 *	<tt>public static void main(String[] argv) { main(argv.length, argv); }</tt>
	 */
	@JSExport
	public static void main(String[] argv) { main(argv.length, argv); }
}
