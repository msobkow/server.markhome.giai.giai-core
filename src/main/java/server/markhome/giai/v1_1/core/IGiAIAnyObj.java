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
 *	The IGiAIAnyObj interface is a rich specification of all the system-level interfaces expected at runtime by the system which are available at various times during processing. All of the methods can theoretically return null at certain points during normal system operations, so be careful in your code to allow for that.
 *
 *	@since 2016
 *	@author Mark Sobkow (mark.sobkow@gmail.com)
 */
public interface IGiAIAnyObj extends JSObject {

	/**
	 *	The service singleton has to be thread-safe.
	 */
	@JSProperty
	static final IGiAIMtReference singleton = IGiAIMtReference.getService().getInstance(null);

	/**
	 *	Get the service singleton that provides the getInstance() implementations.
	 *
	 *	@return The service singleton that provides the getInstance() implementations.
	 */
	@JSExport
	public static IGiAIAnyObj getService() {
		IGiAIAnyObj ref = ((IGiAIAnyObj)(singleton.get()));
		if (ref == null) {
			ref = new GiAIAnyObj();
			singleton.set(null, ref);
			ref = ((IGiAIAnyObj)(singleton.get()));
		}
		return((IGiAIAnyObj)ref);
	}

	/**
	 *	Get the service singleton that provides the getInstance() implementations specifying the initial service provider to use if the singleton has to be constructed.
	 *
	 *	@return The service singleton that provides the getInstance() implementations specifying the initial service provider to use if the singleton has to be constructed.
	 */
	@JSExport
	public static IGiAIAnyObj getService(IGiAIAnyObj initObj) {
		IGiAIAnyObj ref = ((IGiAIAnyObj)(singleton.get()));
		if (ref == null) {
			ref = new GiAIAnyObj(initObj);
			singleton.set(null, ref);
			ref = ((IGiAIAnyObj)(singleton.get()));
		}
		return((IGiAIAnyObj)ref);
	}

	@JSProperty
	public static final long NullOid = 0xc;

	@JSProperty
	public static final long Null = 0x0;

	@JSProperty
	public static final long NotNull = 0xc;

	@JSProperty
	public static final long MaskNull = 0xc;

	/**
	 *	Does this Oid indicate a Null value?
	 *
	 *	@param value
	 *
	 *	@return True if the Oid indicates a Null value, otherwise false.
	 */
	@JSExport
	public static boolean isNull(long value) {
		return((value & MaskNull) == Null);
	}

	/**
	 *	Does this Oid indicate a Not Null value?
	 *
	 *	@param value
	 *
	 *	@return True if the Oid indicates a Not Null value, otherwise false.
	 */
	@JSExport
	public static boolean isNotNull(long value) {
		return((value & MaskNull) == NotNull);
	}

	@JSProperty
	public static final long RequiredOid = 0xa;

	@JSProperty
    public static final long Optional = 0x0;

	@JSProperty
	public static final long Required = 0xa;

	@JSProperty
	public static final long MaskRequired = 0xa;

	/**
	 *	Does this Oid indicate a Required value?
	 *
	 *	@param value
	 *
	 *	@return True if the Oid indicates a Required value, otherwise false.
	 */
	@JSExport
	public static boolean isRequired(long value) {
		return((value & MaskRequired) == Required);
	}

	/**
	 *	Does this Oid indicate an Optional value?
	 *
	 *	@param value
	 *
	 *	@return True if the Oid indicates an Optional value, otherwise false.
	 */
	@JSExport
	public static boolean isOptional(long value) {
		return((value & MaskRequired) == Optional);
	}

	@JSProperty
	public static final long ModifiableOid = 0x8;

	@JSProperty
	public static final long ReadOnly = 0x0;

	@JSProperty
    public static final long Modifiable = 0x8;

	@JSProperty
	public static final long MaskModifiable = 0x8;

	/**
	 *	Does this Oid indicate a Modifiable value?
	 *
	 *	@param value
	 *
	 *	@return True if the Oid indicates a Modifiable value, otherwise false.
	 */
	@JSExport
	public static boolean isModifiable(long value) {
		return((value & MaskModifiable) == Modifiable);
	}

	/**
	 *	Does this Oid indicate a Read Only value?
	 *
	 *	@param value
	 *
	 *	@return True if the Oid indicates a Read Only value, otherwise false.
	 */
	@JSExport
	public static boolean isReadOnly(long value) {
		return((value & MaskModifiable) == ReadOnly);
	}

	@JSProperty
	public static final long StaticOid = 0x4;

	@JSProperty
    public static final long Virtual = 0x0;

	@JSProperty
	public static final long Static = 0x4;

	@JSProperty
	public static final long MaskStatic = 0x4;

	/**
	 *	Does this Oid indicate a Static value? Static values are usually implemented a singletons. Static values are never virtual because they can't be dereferenced from an instance that would support operator/method overloading.
	 *
	 *	@param value
	 *
	 *	@return True if the Oid indicates a Static value, otherwise false.
	 */
	@JSExport
	public static boolean isStatic(long value) {
		return((value & MaskStatic) == Static);
	}

	/**
	 *	Does this Oid indicate a Virtual value?  Virtual values are usually implemented as object properties. A virtual value implies dynamic sizing for arrays as well.
	 *
	 *	@param value
	 *
	 *	@return True if the Oid indicates a Virtual value, otherwise false.
	 */
	@JSExport
	public static boolean isVirtual(long value) {
		return((value & MaskStatic) == Virtual);
	}

	@JSProperty
	public static final long UnknownOid = 0x2;

	@JSProperty
	public static final long Unknown = 0x0;

	@JSProperty
	public static final long Known = 0x2;

	@JSProperty
	public static final long MaskUnknown = 0x2;

	/**
	 *	Does this Oid indicate an Unknown value? Unknown values are statistically irrelevant because they deviate by more than 30 percent from the average and the median.
	 *
	 *	@param value
	 *
	 *	@return True if the Oid indicates an Unknown value, otherwise false.
	 */
	@JSExport
	public static boolean isUnknown(long value) {
		return((value & MaskUnknown) == Unknown);
	}

	/**
	 *	Does this Oid indicate a Known value?  Known values are statistically relevant, though not necessarily strongly so.  They deviate by no more than 30 percent from the average or the median; either will qualify the value as relevant.
	 *
	 *	@param value
	 *
	 *	@return True if the Oid indicates a Known value, otherwise false.
	 */
	@JSExport
	public static boolean isKnown(long value) {
		return((value & MaskUnknown) == Known);
	}

	@JSProperty
	public static final long PKeyOid = 0x1;

	@JSProperty
	public static final long IsPKey = 0x1;

	@JSProperty
	public static final long MaskPKey = 0x1;

	/**
	 *	Does this Oid indicate a Primary Key value? Primary Key values are essential to the operation of the code.
	 *
	 *	@param value
	 *
	 *	@return True if the Oid indicates a Primary Key value, otherwise false.
	 */
	@JSExport
	public static boolean isPKey(long value) {
		return((value & MaskPKey) == IsPKey);
	}

	/**
	 *	Does this Oid indicate a Data value?  Any value which isn't part of the primary key must be data.
	 *
	 *	@param value
	 *
	 *	@return True if the Oid indicates a Data value, otherwise false.
	 */
	@JSExport
	public static boolean isData(long value) {
		return((value & MaskPKey) == 0x0);
	}

	@JSProperty
	public static final long HistoricalOid = 0x0e;

	@JSProperty
	public static final long IsHistorical = 0x0e;

	@JSProperty
	public static final long MaskHistorical = 0x0e;

	/**
	 *	Does this Oid indicate a Historical value? Historical values are essential for restoring prior versions of modifiable data.
	 *
	 *	@param value
	 *
	 *	@return True if the Oid indicates a Historical value, otherwise false.
	 */
	@JSExport
	public static boolean isHistorical(long value) {
		return((value & MaskHistorical) == IsHistorical);
	}

	/**
	 *	Does this Oid indicate a Current value?  Any value which isn't part of the history primary key must be data.
	 *
	 *	@param value
	 *
	 *	@return True if the Oid indicates Current value, otherwise false.
	 */
	@JSExport
	public static boolean isCurrent(long value) {
		return((value & MaskHistorical) == 0x0);
	}

	@JSProperty
	public static final long RecordOid = 0x0c;

	@JSProperty
	public static final long IsRecord = 0x0c;

	@JSProperty
	public static final long MaskRecord = 0x0c;

	/**
	 *	Does this Oid indicate a Record value? Records are essential to the operation of the code.
	 *
	 *	@param value
	 *
	 *	@return True if the Oid indicates a Record value, otherwise false.
	 */
	@JSExport
	public static boolean isRecord(long value) {
		return((value & MaskRecord) == IsRecord);
	}

	/**
	 *	Does this Oid indicate something other than a Record?  All values are either Records or they are not.
	 *
	 *	@param value
	 *
	 *	@return True if the Oid does not indicate a Record value, otherwise false.
	 */
	@JSExport
	public static boolean isNotRecord(long value) {
		return((value & MaskRecord) == 0x0);
	}

	@JSProperty
	public static final long KeyOid = 0x08;

	@JSProperty
	public static final long IsKey = 0x08;

	@JSProperty
	public static final long MaskKey = 0x08;

	/**
	 *	Does this Oid indicate a Key value? Key values are imporant for improving the performance of code.
	 *
	 *	@param value
	 *
	 *	@return True if the Oid indicates a Key value, otherwise false.
	 */
	@JSExport
	public static boolean isKey(long value) {
		return((value & MaskKey) == IsKey);
	}

	/**
	 *	Does this Oid indicate a non-Key value?  Any value is either part of a key or it is not.
	 *
	 *	@param value
	 *
	 *	@return True if the Oid indicates a non-Key value, otherwise false.
	 */
	@JSExport
	public static boolean isNotKey(long value) {
		return((value & MaskKey) == 0x0);
	}

	@JSProperty
	public static final long SentOid = 0x04;

	@JSProperty
	public static final long IsSentObject = 0x04;

	@JSProperty
	public static final long MaskSentObject = 0x04;

	/**
	 *	Does this Oid indicate a Sent value? All communications are presumed to be bi-directional with a response received for every request sent.
	 *
	 *	@param value
	 *
	 *	@return True if the Oid indicates a Sent value, otherwise false.
	 */
	@JSExport
	public static boolean wasSent(long value) {
		return((value & MaskSentObject) == IsSentObject);
	}

	/**
	 *	Does this Oid indicate a Received value?  The fact that a value wasn't sent does not mean it was received; it could have come from data or some input stream.
	 *
	 *	@param value
	 *
	 *	@return True if the Oid indicates a Received value, otherwise false.
	 */
	@JSExport
	public static boolean wasReceived(long value) {
		return((value & MaskSentObject) == 0x0);
	}

	@JSProperty
	public static final long VisibleOid = 0x02;

	@JSProperty
	public static final long IsVisible = 0x02;

	@JSProperty
	public static final long MaskVisible = 0x02;

	/**
	 *	Does this Oid indicate a Visible value? Visible values can be presented to the user, though user preferences might hide the value.
	 *
	 *	@param value
	 *
	 *	@return True if the Oid indicates a Visible value, otherwise false.
	 */
	@JSExport
	public static boolean isVisbile(long value) {
		return((value & MaskVisible) == IsVisible);
	}

	/**
	 *	Does this Oid indicate an Invisible value? Invisible values should never appear to the user except in error messages.
	 *
	 *	@param value
	 *
	 *	@return True if the Oid indicates an Invisible value, otherwise false.
	 */
	@JSExport
	public static boolean isInvisble(long value) {
		return((value & MaskVisible) == 0x0);
	}

	@JSProperty
	public static final long InstanceOid = 0x01;

	@JSProperty
	public static final long IsInstance = 0x01;

	@JSProperty
	public static final long MaskInstance = 0x01;

	/**
	 *	Does this Oid indicate an Instance value? Instance values are usually from a data object or buffer.
	 *
	 *	@param value
	 *
	 *	@return True if the Oid indicates an Instance value, otherwise false.
	 */
	@JSExport
	public static boolean isInstance(long value) {
		return((value & MaskInstance) == IsInstance);
	}

	/**
	 *	Does this Oid indicate an Array value? All values are either instances or arrays of instances.
	 *
	 *	@param value
	 *
	 *	@return True if the Oid indicates an Array value, otherwise false.
	 */
	@JSExport
	public static boolean isArray(long value) {
		return((value & MaskInstance) == 0x0);
	}

	@JSProperty
	public final static long FlagMask		= 0x7f00000000000000L;

	@JSProperty
	public final static long SchemaIdMask	= 0x00ffff0000000000L;

	@JSProperty
	public final static long OidMask		= 0x000000ffffff0000L;

	@JSProperty
	public final static long IndexMask		= 0x000000000000ffffL;

	@JSProperty
	public final static long MtReferenceBaseOid = 0x010000L;

	@JSProperty
	public final static long MtReferenceBaseArrayOid = MtReferenceBaseOid | ArrayOid;

	@JSProperty
	public final static long MtReferenceBaseVArrayOid = MtReferenceBaseOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long AnyObjOid = 0x020000L;

	@JSProperty
	public final static long AnyObjArrayOid = AnyObjOid | ArrayOid;

	@JSProperty
	public final static long AnyObjVArrayOid = AnyObjOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long LibEntryOid = 0x030000L;

	@JSProperty
	public final static long LibEntryArrayOid = LibEntryOid | ArrayOid;

	@JSProperty
	public final static long LibEntryVArrayOid = LibEntryOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long BlobOid = 0x040000L;

	@JSProperty
	public final static long BlobArrayOid = BlobOid | ArrayOid;

	@JSProperty
	public final static long BlobVArrayOid = BlobOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long BooleanOid = 0x050000L;

	@JSProperty
	public final static long BooleanArrayOid = BooleanOid | ArrayOid;

	@JSProperty
	public final static long BooleanVArrayOid = BooleanOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long CharOid = 0x060000L;

	@JSProperty
	public final static long CharArrayOid = CharOid | ArrayOid;

	@JSProperty
	public final static long CharVArrayOid = CharOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long Utf8CharOid = 0x070000L;

	@JSProperty
	public final static long Utf8CharArrayOid = Utf8CharOid | ArrayOid;

	@JSProperty
	public final static long Utf8CharVArrayOid = Utf8CharOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long Utf16CharOid = 0x080000L;

	@JSProperty
	public final static long Utf16CharArrayOid = Utf16CharOid | ArrayOid;

	@JSProperty
	public final static long Utf16CharVArrayOid = Utf16CharOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long Utf32CharOid = 0x090000L;

	@JSProperty
	public final static long Utf32CharArrayOid = Utf32CharOid | ArrayOid;

	@JSProperty
	public final static long Utf32CharVArrayOid = Utf32CharOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long Int8Oid = 0x0a0000L;

	@JSProperty
	public final static long Int8ArrayOid = Int8Oid | ArrayOid;

	@JSProperty
	public final static long Int8VArrayOid = Int8Oid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long Int16Oid = 0x0b0000L;

	@JSProperty
	public final static long Int16ArrayOid = Int16Oid | ArrayOid;

	@JSProperty
	public final static long Int16VArrayOid = Int16Oid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long Int32Oid = 0x0c0000L;

	@JSProperty
	public final static long Int32ArrayOid = Int32Oid | ArrayOid;

	@JSProperty
	public final static long Int32VArrayOid = Int32Oid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long Int64Oid = 0x0d0000L;

	@JSProperty
	public final static long Int64ArrayOid = Int64Oid | ArrayOid;

	@JSProperty
	public final static long Int64VArrayOid = Int64Oid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long ByteOid = Int8Oid;

	@JSProperty
	public final static long ByteArrayOid = Int8ArrayOid;

	@JSProperty
	public final static long ByteVArrayOid = Int8VArrayOid;

	@JSProperty
	public final static long ShortOid = Int16Oid;

	@JSProperty
	public final static long ShortArrayOid = Int16ArrayOid;

	@JSProperty
	public final static long ShortVArrayOid = Int16VArrayOid;

	@JSProperty
	public final static long IntegerOid = Int32Oid;

	@JSProperty
	public final static long IntegerArrayOid = Int32ArrayOid;

	@JSProperty
	public final static long IntegerVArrayOid = Int32VArrayOid;

	@JSProperty
	public final static long LongOid = Int64Oid;

	@JSProperty
	public final static long LongArrayOid = Int64ArrayOid;

	@JSProperty
	public final static long LongVArrayOid = Int64VArrayOid;

	@JSProperty
	public final static long FloatOid = 0x0e0000L;

	@JSProperty
	public final static long FloatArrayOid = FloatOid | ArrayOid;

	@JSProperty
	public final static long FloatVArrayOid = FloatOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long DoubleOid = 0x0f0000L;

	@JSProperty
	public final static long DoubleArrayOid = DoubleOid | ArrayOid;

	@JSProperty
	public final static long DoubleVArrayOid = DoubleOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long NumberOid = 0x100000L;

	@JSProperty
	public final static long NumberArrayOid = NumberOid | ArrayOid;

	@JSProperty
	public final static long NumberVArrayOid = NumberOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long NmTokenOid = 0x110000L;

	@JSProperty
	public final static long NmTokenArrayOid = NmTokenOid | ArrayOid;

	@JSProperty
	public final static long NmTokenVArrayOid = NmTokenOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long NmTokensOid = 0x120000L;

	@JSProperty
	public final static long NmTokensArrayOid = NmTokensOid | ArrayOid;

	@JSProperty
	public final static long NmTokensVArrayOid = NmTokensOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long LocalDateOid = 0x130000L;

	@JSProperty
	public final static long LocalDateArrayOid = LocalDateOid | ArrayOid;

	@JSProperty
	public final static long LocalDateVArrayOid = LocalDateOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long LocalTimeOid = 0x140000L;

	@JSProperty
	public final static long LocalTimeArrayOid = LocalTimeOid | ArrayOid;

	@JSProperty
	public final static long LocalTimeVArrayOid = LocalTimeOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long LocalDateTimeOid = 0x150000L;

	@JSProperty
	public final static long LocalDateTimeArrayOid = LocalDateTimeOid | ArrayOid;

	@JSProperty
	public final static long LocalDateTimeVArrayOid = LocalDateTimeOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long TzDateOid = 0x160000L;

	@JSProperty
	public final static long TzDateArrayOid = TzDateOid | ArrayOid;

	@JSProperty
	public final static long TzDateVArrayOid = TzDateOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long TzDateTimeOid = 0x170000L;

	@JSProperty
	public final static long TzDateTimeArrayOid = TzDateTimeOid | ArrayOid;

	@JSProperty
	public final static long TzDateTimeVArrayOid = TzDateTimeOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long TzTimeOid = 0x180000L;

	@JSProperty
	public final static long TzTimeArrayOid = TzTimeOid | ArrayOid;

	@JSProperty
	public final static long TzTimeVArrayOid = TzTimeOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long StringOid = 0x190000L;

	@JSProperty
	public final static long StringArrayOid = StringOid | ArrayOid;

	@JSProperty
	public final static long StringVArrayOid = StringOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long TokenOid = 0x1a0000L;

	@JSProperty
	public final static long TokenArrayOid = TokenOid | ArrayOid;

	@JSProperty
	public final static long TokenVArrayOid = TokenOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long TokensOid = 0x1b0000L;

	@JSProperty
	public final static long TokensArrayOid = TokensOid | ArrayOid;

	@JSProperty
	public final static long TokensVArrayOid = TokensOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long Md5KeyHashOid = 0x1d0000L;

	@JSProperty
	public final static long Md5KeyHashArrayOid = Md5KeyHashOid | ArrayOid;

	@JSProperty
	public final static long Md5KeyHashVArrayOid = Md5KeyHashOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long Sha224KeyHashOid = 0x1d0000L;

	@JSProperty
	public final static long Sha224KeyHashArrayOid = Sha224KeyHashOid | ArrayOid;

	@JSProperty
	public final static long Sha224KeyHashVArrayOid = Sha224KeyHashOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long Sha256KeyHashOid = 0x1e0000L;

	@JSProperty
	public final static long Sha256KeyHashArrayOid = Sha256KeyHashOid | ArrayOid;

	@JSProperty
	public final static long Sha256KeyHashVArrayOid = Sha256KeyHashOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long Sha384KeyHashOid = 0x1f0000L;

	@JSProperty
	public final static long Sha384KeyHashArrayOid = Sha384KeyHashOid | ArrayOid;

	@JSProperty
	public final static long Sha384KeyHashVArrayOid = Sha384KeyHashOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long Sha512KeyHashOid = 0x200000L;

	@JSProperty
	public final static long Sha512KeyHashArrayOid = Sha512KeyHashOid | ArrayOid;

	@JSProperty
	public final static long Sha512KeyHashVArrayOid = Sha512KeyHashOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long Sha3224KeyHashOid = 0x210000L;

	@JSProperty
	public final static long Sha3224KeyHashArrayOid = Sha3224KeyHashOid | ArrayOid;

	@JSProperty
	public final static long Sha3224KeyHashVArrayOid = Sha3224KeyHashOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long Sha3256KeyHashOid = 0x220000L;

	@JSProperty
	public final static long Sha3256KeyHashArrayOid = Sha3256KeyHashOid | ArrayOid;

	@JSProperty
	public final static long Sha3256KeyHashVArrayOid = Sha3256KeyHashOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long Sha3384KeyHashOid = 0x230000L;

	@JSProperty
	public final static long Sha3384KeyHashArrayOid = Sha3384KeyHashOid | ArrayOid;

	@JSProperty
	public final static long Sha3384KeyHashVArrayOid = Sha3384KeyHashOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long Sha3512KeyHashOid = 0x240000L;

	@JSProperty
	public final static long Sha3512KeyHashArrayOid = Sha3512KeyHashOid | ArrayOid;

	@JSProperty
	public final static long Sha3512KeyHashVArrayOid = Sha3512KeyHashOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long EnumOid = 0x250000L;

	@JSProperty
	public final static long EnumArrayOid = EnumOid | ArrayOid;

	@JSProperty
	public final static long EnumVArrayOid = EnumOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long Id8Oid = 0x260000L;

	@JSProperty
	public final static long Id8ArrayOid = Id8Oid | ArrayOid;

	@JSProperty
	public final static long Id8VArrayOid = Id8Oid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long Id16Oid = 0x270000L;

	@JSProperty
	public final static long Id16ArrayOid = Id16Oid | ArrayOid;

	@JSProperty
	public final static long Id16VArrayOid = Id16Oid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long Id32Oid = 0x280000L;

	@JSProperty
	public final static long Id32ArrayOid = Id32Oid | ArrayOid;

	@JSProperty
	public final static long Id32VArrayOid = Id32Oid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long Id64Oid = 0x290000L;

	@JSProperty
	public final static long Id64ArrayOid = Id64Oid | ArrayOid;

	@JSProperty
	public final static long Id64VArrayOid = Id64Oid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long UInt8Oid = 0x2a0000L;

	@JSProperty
	public final static long UInt8ArrayOid = UInt8Oid | ArrayOid;

	@JSProperty
	public final static long UInt8VArrayOid = UInt8Oid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long UInt16Oid = 0x2b0000L;

	@JSProperty
	public final static long UInt16ArrayOid = UInt16Oid | ArrayOid;

	@JSProperty
	public final static long UInt16VArrayOid = UInt16Oid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long UInt32Oid = 0x2c0000L;

	@JSProperty
	public final static long UInt32ArrayOid = UInt32Oid | ArrayOid;

	@JSProperty
	public final static long UInt32VArrayOid = UInt32Oid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long UInt64Oid = 0x2d0000L;

	@JSProperty
	public final static long UInt64ArrayOid = UInt64Oid | ArrayOid;

	@JSProperty
	public final static long UInt64VArrayOid = UInt64Oid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long UuidOid = 0x2e0000L;

	@JSProperty
	public final static long UuidArrayOid = UuidOid | ArrayOid;

	@JSProperty
	public final static long UuidVArrayOid = UuidOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long Uuid6Oid = 0x2f0000L;

	@JSProperty
	public final static long Uuid6ArrayOid = Uuid6Oid | ArrayOid;

	@JSProperty
	public final static long Uuid6VArrayOid = Uuid6Oid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long ArgumentExceptionOid = 0x300000L;

	@JSProperty
	public final static long ArgumentOverflowExceptionOid = 0x310000L;

	@JSProperty
	public final static long ArgumentRangeExceptionOid = 0x320000L;

	@JSProperty
	public final static long ArgumentUnderflowExceptionOid = 0x330000L;

	@JSProperty
	public final static long BigDecimalUtilOid = 0x340000L;

	@JSProperty
	public final static long CachedMessageLogOid = 0x350000L;

	@JSProperty
	public final static long CannotDeleteNewInstanceExceptionOid = 0x360000L;

	@JSProperty
	public final static long CannotMoveEditedObjectExceptionOid = 0x370000L;

	@JSProperty
	public final static long CollisionDetectedExceptionOid = 0x380000L;

	@JSProperty
	public final static long ConsoleMessageLogOid = 0x390000L;

	@JSProperty
	public final static long DataNotFoundExceptionOid = 0x3a0000L;

	@JSProperty
	public final static long DbExceptionOid = 0x3b0000L;

	@JSProperty
	public final static long DbUtilOid = 0x3c0000L;

	@JSProperty
	public final static long DependentsDetectedExceptionOid = 0x3d0000L;

	@JSProperty
	public final static long EditAlreadyOpenExceptionOid = 0x3e0000L;

	@JSProperty
	public final static long EmptyArgumentExceptionOid = 0x3f0000L;

	@JSProperty
	public final static long FireOnInstanceOfOid = 0x400000L;

	@JSProperty
	public final static long FiringListOid = 0x410000L;

	@JSProperty
	public final static long HostAddrOid = 0x420000L;

	@JSProperty
	public final static long InvalidArgumentExceptionOid = 0x430000L;

	@JSProperty
	public final static long InvalidStateExceptionOid = 0x440000L;

	@JSProperty
	public final static long KeyHashBaseOid = 0x450000L;

	@JSProperty
	public final static long MessageLogOid = 0x460000L;

	@JSProperty
	public final static long MtBooleanOid = 0x470000L;

	@JSProperty
	public final static long MtBooleanArrayOid = MtBooleanOid | ArrayOid;

	@JSProperty
	public final static long MtBooleanVArrayOid = MtBooleanOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtByteOid = 0x480000L;

	@JSProperty
	public final static long MtByteArrayOid = MtByteOid | ArrayOid;

	@JSProperty
	public final static long MtByteVArrayOid = MtByteOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtConfidence16Oid = 0x490000L;

	@JSProperty
	public final static long MtConfidence16ArrayOid = MtConfidence16Oid | ArrayOid;

	@JSProperty
	public final static long MtConfidence16VArrayOid = MtConfidence16Oid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtConfidence32Oid = 0x4a0000L;

	@JSProperty
	public final static long MtConfidence32ArrayOid = MtConfidence32Oid | ArrayOid;

	@JSProperty
	public final static long MtConfidence32VArrayOid = MtConfidence32Oid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtConfidence64Oid = 0x4b0000;

	@JSProperty
	public final static long MtConfidence64ArrayOid = MtConfidence64Oid | ArrayOid;

	@JSProperty
	public final static long MtConfidence64VArrayOid = MtConfidence64Oid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtConfidence8Oid = 0x4c0000L;

	@JSProperty
	public final static long MtConfidence8ArrayOid = MtConfidence8Oid | ArrayOid;

	@JSProperty
	public final static long MtConfidence8VArrayOid = MtConfidence8Oid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtDoubleOid = 0x4d0000L;

	@JSProperty
	public final static long MtDoubleArrayOid = MtDoubleOid | ArrayOid;

	@JSProperty
	public final static long MtDoubleVArrayOid = MtDoubleOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtFloatOid = 0x4e0000L;

	@JSProperty
	public final static long MtFloatArrayOid = MtFloatOid | ArrayOid;

	@JSProperty
	public final static long MtFloatVArrayOid = MtFloatOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtHostAddrOid = 0x4f0000L;

	@JSProperty
	public final static long MtHostAddrArrayOid = MtHostAddrOid | ArrayOid;

	@JSProperty
	public final static long MtHostAddrVArrayOid = MtHostAddrOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtInt16Oid = 0x500000L;

	@JSProperty
	public final static long MtInt16ArrayOid = MtInt16Oid | ArrayOid;

	@JSProperty
	public final static long MtInt16VArrayOid = MtInt16Oid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtInt32Oid = 0x510000L;

	@JSProperty
	public final static long MtInt32ArrayOid = MtInt32Oid | ArrayOid;

	@JSProperty
	public final static long MtInt32VArrayOid = MtInt32Oid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtInt64Oid = 0x520000L;

	@JSProperty
	public final static long MtInt64ArrayOid =MtInt64Oid | ArrayOid; 

	@JSProperty
	public final static long MtInt64VArrayOid = MtInt64Oid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtInt8Oid = 0x530000L;

	@JSProperty
	public final static long MtInt8ArrayOid =  MtInt8Oid | ArrayOid;

	@JSProperty
	public final static long MtInt8VArrayOid = MtInt8Oid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtLocalDateOid = 0x540000L;

	@JSProperty
	public final static long MtLocalDateArrayOid = MtLocalDateOid | ArrayOid;

	@JSProperty
	public final static long MtLocalDateVArrayOid = MtLocalDateOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtLocalTimeOid = 0x550000L;

	@JSProperty
	public final static long MtLocalTimeArrayOid = MtLocalTimeOid | ArrayOid;

	@JSProperty
	public final static long MtLocalTimeVArrayOid = MtLocalTimeOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtLocalTimestampOid = 0x560000L;

	@JSProperty
	public final static long MtLocalTimestampArrayOid = MtLocalTimestampOid | ArrayOid;

	@JSProperty
	public final static long MtLocalTimestampVArrayOid = MtLocalTimestampOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtTzDateOid = 0x570000L;

	@JSProperty
	public final static long MtTzDateArrayOid = MtTzDateOid | ArrayOid;

	@JSProperty
	public final static long MtTzDateVArrayOid = MtTzDateOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtTzTimeOid = 0x580000L;

	@JSProperty
	public final static long MtTzTimeArrayOid = MtTzTimeOid | ArrayOid;

	@JSProperty
	public final static long MtTzTimeVArrayOid = MtTzTimeOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtTzTimestampOid = 0x590000L;

	@JSProperty
	public final static long MtTzTimestampArrayOid = MtTzTimestampOid | ArrayOid;

	@JSProperty
	public final static long MtTzTimestampVArrayOid = MtTzTimestampOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtMd5KeyHashOid = 0x5a0000L;

	@JSProperty
	public final static long MtMd5KeyHashArrayOid = MtMd5KeyHashOid | ArrayOid;

	@JSProperty
	public final static long MtMd5KeyHashVArrayOid = MtMd5KeyHashOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtNmTokenOid = 0x5b0000L;

	@JSProperty
	public final static long MtNmTokenArrayOid = MtNmTokenOid | ArrayOid;

	@JSProperty
	public final static long MtNmTokenVArrayOid = MtNmTokenOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtNmTokensOid = 0x5c0000L;

	@JSProperty
	public final static long MtNmTokensArrayOid = MtNmTokensOid | ArrayOid;

	@JSProperty
	public final static long MtNmTokensVArrayOid = MtNmTokensOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtReferenceOid = 0x5d0000L;

	@JSProperty
	public final static long MtReferenceArrayOid = MtReferenceOid | ArrayOid;

	@JSProperty
	public final static long MtReferenceVArrayOid = MtReferenceOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtResourceOid = 0x5e0000L;

	@JSProperty
	public final static long MtResourceArrayOid = MtResourceOid | ArrayOid;

	@JSProperty
	public final static long MtResourceVArrayOid = MtResourceOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtResourceBundleOid = 0x5f0000L;

	@JSProperty
	public final static long MtResourceBundleArrayOid = MtResourceBundleOid | ArrayOid;

	@JSProperty
	public final static long MtResourceBundleVArrayOid = MtResourceBundleOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtSha224KeyHashOid = 0x600000L;

	@JSProperty
	public final static long MtSha224KeyHashArrayOid = MtSha224KeyHashOid | ArrayOid;

	@JSProperty
	public final static long MtSha224KeyHashVArrayOid = MtSha224KeyHashOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtSha256KeyHashOid = 0x610000L;

	@JSProperty
	public final static long MtSha256KeyHashArrayOid = MtSha256KeyHashOid | ArrayOid;

	@JSProperty
	public final static long MtSha256KeyHashVArrayOid = MtSha256KeyHashOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtSha384KeyHashOid = 0x620000L;

	@JSProperty
	public final static long MtSha384KeyHashArrayOid = MtSha384KeyHashOid | ArrayOid;

	@JSProperty
	public final static long MtSha384KeyHashVArrayOid = MtSha384KeyHashOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtSha512KeyHashOid = 0x630000L;

	@JSProperty
	public final static long MtSha512KeyHashArrayOid = MtSha512KeyHashOid | ArrayOid;

	@JSProperty
	public final static long MtSha512KeyHashVArrayOid = MtSha512KeyHashOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtSha3224KeyHashOid = 0x640000L;

	@JSProperty
	public final static long MtSha3224KeyHashArrayOid = MtSha3224KeyHashOid | ArrayOid;

	@JSProperty
	public final static long MtSha3224KeyHashVArrayOid = MtSha3224KeyHashOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtSha3256KeyHashOid = 0x650000L;

	@JSProperty
	public final static long MtSha3256KeyHashArrayOid = MtSha3256KeyHashOid | ArrayOid;

	@JSProperty
	public final static long MtSha3256KeyHashVArrayOid = MtSha3256KeyHashOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtSha3384KeyHashOid = 0x660000L;

	@JSProperty
	public final static long MtSha3384KeyHashArrayOid = MtSha3384KeyHashOid | ArrayOid;

	@JSProperty
	public final static long MtSha3384KeyHashVArrayOid = MtSha3384KeyHashOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtSha3512KeyHashOid = 0x670000L;

	@JSProperty
	public final static long MtSha3512KeyHashArrayOid = MtSha3512KeyHashOid | ArrayOid;

	@JSProperty
	public final static long MtSha3512KeyHashVArrayOid = MtSha3512KeyHashOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtStringOid = 0x680000L;

	@JSProperty
	public final static long MtStringArrayOid = MtStringOid | ArrayOid;

	@JSProperty
	public final static long MtStringVArrayOid = MtStringOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtTokenOid = 0x690000L;

	@JSProperty
	public final static long MtTokenArrayOid = MtTokenOid | ArrayOid;

	@JSProperty
	public final static long MtTokenVArrayOid = MtTokenOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtTokensOid = 0x6a0000L;

	@JSProperty
	public final static long MtTokensArrayOid = MtTokensOid | ArrayOid;

	@JSProperty
	public final static long MtTokensVArrayOid = MtTokensOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtTriStateOid = 0x6b0000L;

	@JSProperty
	public final static long MtTriStateArrayOid = MtTriStateOid | ArrayOid;

	@JSProperty
	public final static long MtTriStateVArrayOid = MtTriStateOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtUInt16Oid = 0x6c0000L;

	@JSProperty
	public final static long MtUInt16ArrayOid = MtUInt16Oid | ArrayOid;

	@JSProperty
	public final static long MtUInt16VArrayOid = MtUInt16Oid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtUInt32Oid = 0x6d0000L;

	@JSProperty
	public final static long MtUInt32ArrayOid = MtUInt32Oid | ArrayOid;

	@JSProperty
	public final static long MtUInt32VArrayOid = MtUInt32Oid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtUInt64Oid = 0x6e0000L;

	@JSProperty
	public final static long MtUInt64ArrayOid = MtUInt64Oid | ArrayOid;

	@JSProperty
	public final static long MtUInt64VArrayOid = MtUInt64Oid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtUInt8Oid = 0x6f0000L;

	@JSProperty
	public final static long MtUInt8ArrayOid = MtUInt8Oid | ArrayOid;

	@JSProperty
	public final static long MtUInt8VArrayOid = MtUInt8Oid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtUrlOid = 0x700000L;

	@JSProperty
	public final static long MtUrlArrayOid = MtUrlOid | ArrayOid;

	@JSProperty
	public final static long MtUrlVArrayOid = MtUrlOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtUtf8StringOid = 0x710000L;

	@JSProperty
	public final static long MtUtf8StringArrayOid = MtUtf8StringOid | ArrayOid;

	@JSProperty
	public final static long MtUtf8StringVArrayOid = MtUtf8StringOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtUtf16StringOid = 0x720000L;

	@JSProperty
	public final static long MtUtf16StringArrayOid = MtUtf16StringOid | ArrayOid;

	@JSProperty
	public final static long MtUtf16StringVArrayOid = MtUtf16StringOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtUtf32StringOid = 0x730000L;

	@JSProperty
	public final static long MtUtf32StringArrayOid = MtUtf32StringOid | ArrayOid;

	@JSProperty
	public final static long MtUtf32StringVArrayOid = MtUtf32StringOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtUuidOid = 0x740000L;

	@JSProperty
	public final static long MtUuidArrayOid = MtUuidOid | ArrayOid;

	@JSProperty
	public final static long MtUuidVArrayOid = MtUuidOid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MtUuid6Oid = 0x750000L;

	@JSProperty
	public final static long MtUuid6ArrayOid = MtUuid6Oid | ArrayOid;

	@JSProperty
	public final static long MtUuid6VArrayOid = MtUuid6Oid | ArrayOid | InstanceOid;

	@JSProperty
	public final static long MustOverrideExceptionOid = 0x760000L;

	@JSProperty
	public final static long NotImplementedYetExceptionOid = 0x770000L;

	@JSProperty
	public final static long NotSupportedExceptionOid = 0x780000L;

	@JSProperty
	public final static long NullArgumentExceptionOid = 0x790000L;

	@JSProperty
	public final static long OptionalOid = 0x7a0000L;

	@JSProperty
	public final static long PermissionDeniedExceptionOid = 0x7b0000L;

	@JSProperty
	public final static long PrimaryKeyNotNewExceptionOid = 0x7c0000L;

	@JSProperty
	public final static long RelationTypeOid = 0x7d0000L;

	@JSProperty
	public final static long RuntimeExceptionOid = 0x7f0000L;

	@JSProperty
	public final static long StaleCacheDetectedExceptionOid = 0x800000L;

	@JSProperty
	public final static long UniqueIndexViolationExceptionOid = 0x810000L;

	@JSProperty
	public final static long UnrecognizedAttributeExceptionOid = 0x820000L;

	@JSProperty
	public final static long UnresolvedRelationExceptionOid = 0x830000L;

	@JSProperty
	public final static long UnsupportedClassExceptionOid = 0x840000L;

	@JSProperty
	public final static long UsageExceptionOid = 0x850000L;

	@JSProperty
	public final static long XmlCoreContextFactoryOid = 0x860000L;

	@JSProperty
	public final static long XmlCoreContextOid = 0x870000L;

	@JSProperty
	public final static long XmlCoreElementHandlerOid = 0x880000L;

	@JSProperty
	public final static long XmlCoreIso8859EncoderOid = 0x890000L;

	@JSProperty
	public final static long XmlCoreParserOid = 0x8a0000L;

	@JSProperty
	public final static long XmlCoreSaxParserOid = 0x8b00000L;

	@JSProperty
	public final static long XmlFormatterOid = 0x8c0000L;

	@JSProperty
	public final static long NextOid =		0x9b0000L;

	@JSProperty
	public final static long MaxOid =	0xffffff0000L;

	/**
	 *	The LibEntry object for a package always defines the OIDs for the package.
	 */
	public static final long GiAIANYOBJ_OID = AnyObjOid;

	/**
	 *	Get the Oid value that implementations return to identify their class.  Note that you cannot count on an interface always returning the same Oid; only concrete implementations will return the same Oid values. Oids are unique in the runtime; one per instantiable class and a minimum of one per interface.
	 *
	 *	@return Oid value implementations return to identify their class.
	 */
	@JSExport
	public static long getOid() {
		return(GiAIANYOBJ_OID);
	}

	/**
	 *	Get an instance that provides the service method implementations.
	 *
	 *	@return An instance that provides the service method implementations.
	 */
	@JSExport
	public static IGiAIAnyObj getInstance() {
		return(new GiAIAnyObj());
	}

	/**
	 *	Get an instance that provides the service method implementations specifying the initial instance to be referenced.
	 *
	 *	@param initObj The object to use to copy from or reference from the newly created instance.
	 *
	 *	@return The Any instance that provides the service method implementations.
	 */
	 @JSExport
	 public static IGiAIAnyObj getInstance(IGiAIAnyObj initObj) {
		return(new GiAIAnyObj(initObj));
	}

	/**
	 *	Get the public resource name for the parent library.
	 */
	@JSExport
	public static String getParentLibName() {
		return(IGiAILibEntry.GiAI_LIB_PARENT_NAME);
	}

	/**
	 *	Get the parent resource version for this library.
	 */
	@JSExport
	public static String getParentLibVersion() {
		return(IGiAILibEntry.GiAI_LIB_PARENT_VERSION);
	}

	/**
	 *	Get the public resource name for this library.
	 */
	@JSExport
	public static String getLibName() {
		return(IGiAILibEntry.GiAI_LIB_NAME);
	}

	/**
	 *	Get the public version string for this library.
	 */
	@JSExport
	public static String getLibVersion() {
		return(IGiAILibEntry.GiAI_LIB_VERSION);
	}

	/**
	 *	Get the operating system user login name running the application process.
	 *
	 *	@return String Operating system user login name running the application process, treated as case-sensitive by the application code.
	 */
	@JSExport
	public static String getUserLogin() {
		// The generic base objects know absolutely nothing about the state of the world save for information about themselves.
		return(null);
	}

	/**
	 *	Get the operating system group name running the application process.
	 *
	 *	@return String Operating system group name running the application process, treated as case-sensitive by the application code.
	 */
	@JSExport
	public static String getUserGroup() {
		// The generic base objects know absolutely nothing about the state of the world save for information about themselves.
		return(null);
	}

	/**
	 *	Get the operating system host name running the application process.
	 *
	 *	@return String Operating system host name running the application process, treated as case-insensitive and coerced to lowercase by the application code.
	 */
	@JSExport
	public static String getHostName() {
		// The generic base objects know absolutely nothing about the state of the world save for information about themselves.
		return(null);
	}

	/**
	 *	Get the operating system host IP address running the application process. Note that in the case of a load-balanced cluster, more than one physical host might be assigned the same host IP address for access by the load balancer, particularly in network environments managed by Cisco or equivalent hardware.
	 *
	 *	@return String Operating system host name running the application process, treated as case-insensitive and coerced to lowercase by the application code.
	 */
	@JSExport
	public static long getHostIPAddr() {
		// The generic base objects know absolutely nothing about the state of the world save for information about themselves.
		return(0L);
	}

	/**
	 *	Get the process id for this program.
	 *
	 *	@return long Process id
	 */
	@JSExport
	public static long getProcessId() {
		// The generic base objects know absolutely nothing about the state of the world save for information about themselves.
		return(0L);
	}

	/**
	 *	Get the thread id currently executing this code.
	 *
	 *	@return long Thread id
	 */
	@JSExport
	public static long getThreadId() {
		// The generic base objects know absolutely nothing about the state of the world save for information about themselves.
		return(0L);
	}

	/**
	 *	Get the cluster code for this process. The core server uses the system cluster table cluster code value so that it's internal keys will be consistent locally and publicly.  Clients connecting to the server are assigned a generated cluster code guaranteed to be unique in the cluster during runtime and to not be the system cluster code.  This ensures that each host node/program running in the clustered network is using a different cluster code so that it's generated KeyHash ids will truly be unique and distinct without further effort required by the application logic.  The application code relies on this feature to provide maximum throughput and performance of the data processing operations.
	 *
	 *	@return long Cluster code
	 */
	@JSExport
	public static long getClusterCode() {
		// The generic base objects know absolutely nothing about the state of the world save for information about themselves.
		return(0L);
	}

	/**
	 *	Get the cluster id that owns this piece of information.
	 *
	 *	@return IGiAISha256KeyHash Owner's cluster id.
	 */
	@JSExport
	public static IGiAISha256KeyHash getClusterId() {
		// The generic base objects know absolutely nothing about the state of the world save for information about themselves.
		return(null);
	}

	/**
	 *	Get the node id that owns this piece of information resides.
	 *
	 *	@return IGiAISha256KeyHash Data residence node id.
	 */
	@JSExport
	public static IGiAISha256KeyHash getNodeId() {
		// The generic base objects know absolutely nothing about the state of the world save for information about themselves.
		return(null);
	}

	/**
	 *	Get the tenant id that owns this piece of information.
	 *
	 *	@return IGiAISha256KeyHash Owner's tenant id.
	 */
	@JSExport
	public static IGiAISha256KeyHash getTenantId() {
		// The generic base objects know absolutely nothing about the state of the world save for information about themselves.
		return(null);
	}

	/**
	 *	Get the static security group that applies to this piece of information.
	 *
	 *	@return IGiAISha256KeyHash Owner's group id.
	 */
	@JSExport
	public static IGiAISha256KeyHash getSecGroupId() {
		// The generic base objects know absolutely nothing about the state of the world save for information about themselves.
		return(null);
	}

	/**
	 *	Get the id of the user that owns this piece of information.
	 *
	 *	@return IGiAISha256KeyHash Owner's user id.
	 */
	@JSExport
	public static IGiAISha256KeyHash getUserId() {
		// The generic base objects know absolutely nothing about the state of the world save for information about themselves.
		return(null);
	}

	/**
	 *	Get the current session id. Will change between invocations as the threads of this process bind to different data sets.
	 *
	 *	@return IGiAISha256KeyHash Current session id.
	 */
	@JSExport
	public static IGiAISha256KeyHash getSessionId() {
		// The generic base objects know absolutely nothing about the state of the world save for information about themselves.
		return(null);
	}

	/**
	 *	Get the current transaction id. Will change between invocations as the threads of this process bind to different data sets.
	 *
	 *	@return IGiAISha256KeyHash Current transaction id.
	 */
	@JSExport
	public static IGiAISha256KeyHash getTxnId() {
		// The generic base objects know absolutely nothing about the state of the world save for information about themselves.
		return(null);
	}

	/**
	 *	Get the current generation definition. Will change between invocations as the threads of this process bind to different data sets.
	 *
	 *	@return IGiAISha256KeyHash Current generation defintion.
	 */
	@JSExport
	public static IGiAIAnyObj getGenDef() {
		// The generic base objects know absolutely nothing about the state of the world save for information about themselves.
		return(null);
	}

	/**
	 *	Get the current scope generation definition . Will change between invocations as the threads of this process bind to different data sets.
	 *
	 *	@return IGiAISha256KeyHash Current session id.
	 */
	@JSExport
	public static IGiAIAnyObj getScopeDef() {
		// The generic base objects know absolutely nothing about the state of the world save for information about themselves.
		return(null);
	}

	/**
	 *	Get the current object named objName from the current generation definition for the specified qualifyingClass as a starting point. Will change between invocations as the threads of this process bind to different data sets.
	 *
	 *	@return IGiAISha256KeyHash Current object named objName with the specified qualifyingClass.
	 */
	@JSExport
	public static IGiAIAnyObj getNamedObject(Class<?> qualifyingClass, String objName) {
		// The generic base objects know absolutely nothing about the state of the world save for information about themselves.
		return(null);
	}

	/**
	 *	Get the current object named objName from the current generation definition making no presumptions about the qualifyingClass. Will change between invocations as the threads of this process bind to different data sets.
	 *
	 *	@return IGiAISha256KeyHash Current object named objName with an indeterminate qualifyingClass.
	 */
	@JSExport
	public static IGiAIAnyObj getNamedObject(String objName) {
		// The generic base objects know absolutely nothing about the state of the world save for information about themselves.
		return(null);
	}

	/**
	 *	Get the object qualifier for the specified qualifying class from the engine. Will change between invocations as the threads of this process bind to different data sets.
	 *
	 *	@return IGiAISha256KeyHash Current object qualifier for the specified qualifyingClass.
	 */
	@JSExport
	public static IGiAIAnyObj getObjQualifier(Class<?> qualifyingClass) {
		// The generic base objects know absolutely nothing about the state of the world save for information about themselves.
		return(null);
	}

	/**
	 *	Get the current login name for the operating system. Not expected to change between invocations, but might if this program spawns threads owned by different user ids.
	 *
	 *	@return String Current operating system user login name.
	 */
	@JSExport
	public static String getLoginName() {
		// The generic base objects know absolutely nothing about the state of the world save for information about themselves.
		return(null);
	}

	/**
	 *	Get the current user name. Will change between invocations as the threads of this process bind to different data sets.
	 *
	 *	@return String Current user name.
	 */
	@JSExport
	public static String getUserName() {
		// The generic base objects know absolutely nothing about the state of the world save for information about themselves.
		return(null);
	}

	/**
	 *	Get the current session name. Will change between invocations as the threads of this process bind to different data sets.
	 *
	 *	@return String Current session name.
	 */
	@JSExport
	public static String getSessionName() {
		// The generic base objects know absolutely nothing about the state of the world save for information about themselves.
		return(null);
	}

	/**
	 *	Get the current transaction name. Will change between invocations as the threads of this process bind to different data sets.
	 *
	 *	@return String Current transaction name.
	 */
	@JSExport
	public static String getTxnName() {
		// The generic base objects know absolutely nothing about the state of the world save for information about themselves.
		return(null);
	}

	/**
	 *	Get current case-sensitive generation definition name.
	 *
	 *	@return String Current case-sensitive generation definition name.
	 */
	@JSExport
	public static String getGenDefName() {
		// The generic base objects know absolutely nothing about the state of the world save for information about themselves.
		return(null);
	}

	/**
	 *	Get current case-sensitive scoping generation definition name.
	 *
	 *	@return String Current case-sensitive scoping generation definition name.
	 */
	@JSExport
	public static String getScopeGenDefName() {
		// The generic base objects know absolutely nothing about the state of the world save for information about themselves.
		return(null);
	}

	/**
	 *	Get current case-sensitive object name, which might be different than the gen def name, which only defines the data being processed.
	 *
	 *	@return String Current case-sensitive object name.
	 */
	@JSExport
	public static String getObjName() {
		// The generic base objects know absolutely nothing about the state of the world save for information about themselves.
		return(null);
	}

	/**
	 *	Get current case-sensitive object qualified name, which might be different than the gen def name, which only defines the data being processed.
	 *
	 *	@return String Current case-sensitive qualified object name.
	 */
	@JSExport
	public static String getObjQualifiedName() {
		// The generic base objects know absolutely nothing about the state of the world save for information about themselves.
		return(null);
	}

	/**
	 *	Get current case-sensitive object full name, which might be different than the gen def name, which only defines the data being processed.
	 *
	 *	@return String Current case-sensitive object full name.
	 */
	@JSExport
	public static String getObjFullName() {
		// The generic base objects know absolutely nothing about the state of the world save for information about themselves.
		return(null);
	}
}
