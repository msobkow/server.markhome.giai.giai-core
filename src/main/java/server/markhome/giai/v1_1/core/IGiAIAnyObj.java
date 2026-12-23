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

import java.math.*;
import java.time.*;
import java.util.*;

/**
 *	The IGiAIAnyObj interface is a rich specification of all the system-level interfaces expected at runtime by the system which are available at various times during processing. All of the methods can theoretically return null at certain points during normal system operations, so be careful in your code to allow for that.
 *
 *	@since 2016
 *	@author Mark Sobkow (mark.sobkow@gmail.com)
 */
public interface IGiAIAnyObj {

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
			ref = ((IGiAIAnyObj)(singleton.set(null, ref)));
		}
		return(ref);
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
			ref = ((IGiAIAnyObj)(singleton.set(null, ref)));
		}
		return(ref);
	}

	@JSProperty
	public static final long NullOid = 0x40000000L;

	@JSProperty
	public static final long NotNullOid = 0x50000000L;

	@JSProperty
	public static final long Null = 0x0L;

	@JSProperty
	public static final long NotNull = 0x1L;

	@JSProperty
	public static final long MaskNull = 0x1L;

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
	public static final long UnknownOid = 0x60000000L;

	@JSProperty
	public static final long KnownOid = 0x70000000L;

	@JSProperty
	public static final long Unknown = 0x0L;

	@JSProperty
	public static final long Known = 0x2L;

	@JSProperty
	public static final long MaskUnknown = 0x2L;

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
	public static final long StaticOid = 0x80000000L;

	@JSProperty
	public static final long VirtualOid = 0x90000000L;

	@JSProperty
    public static final long IsVirtual = 0x0L;

	@JSProperty
	public static final long IsStatic = 0x4L;

	@JSProperty
	public static final long MaskStatic = 0x4L;

	/**
	 *	Does this Oid indicate a Static value? Static values are usually implemented a singletons. Static values are never virtual because they can't be dereferenced from an instance that would support operator/method overloading.
	 *
	 *	@param value
	 *
	 *	@return True if the Oid indicates a Static value, otherwise false.
	 */
	@JSExport
	public static boolean isStatic(long value) {
		return((value & MaskStatic) == IsStatic);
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
		return((value & MaskStatic) == IsVirtual);
	}

	@JSProperty
	public static final long IsModifiableOid = 0xa0000000L;

	@JSProperty
	public static final long IsReadOnlyOid = 0xb0000000L;

	@JSProperty
	public static final long IsReadOnly = 0x0L;

	@JSProperty
    public static final long IsModifiable = 0x8L;

	@JSProperty
	public static final long MaskIsModifiable = 0x8L;

	/**
	 *	Does this Oid indicate a Modifiable value?
	 *
	 *	@param value
	 *
	 *	@return True if the Oid indicates a Modifiable value, otherwise false.
	 */
	@JSExport
	public static boolean isModifiable(long value) {
		return((value & MaskIsModifiable) == IsModifiable);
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
		return((value & MaskIsModifiable) == IsReadOnly);
	}

	@JSProperty
	public static final long IsRequiredOid = 0xc0000000L;

	@JSProperty
	public static final long IsOptionalOid = 0xd0000000L;

	@JSProperty
    public static final long IsOptional = 0x00L;

	@JSProperty
	public static final long IsRequired = 0x10L;

	@JSProperty
	public static final long MaskIsRequired = 0x10L;

	/**
	 *	Does this Oid indicate a Required value?
	 *
	 *	@param value
	 *
	 *	@return True if the Oid indicates a Required value, otherwise false.
	 */
	@JSExport
	public static boolean isRequired(long value) {
		return((value & MaskIsRequired) == IsRequired);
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
		return((value & MaskIsRequired) == IsOptional);
	}

	@JSProperty
	public static final long PKeyOid = 0xe0000000L;

	@JSProperty
	public static final long DataOid = 0xf0000000L;

	@JSProperty
	public static final long IsData = 0x00L;

	@JSProperty
	public static final long IsPKey = 0x20L;

	@JSProperty
	public static final long MaskPKey = 0x20L;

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
		return((value & MaskPKey) == IsData);
	}

	@JSProperty
	public static final long RecordOid = 0x100000000L;

	@JSProperty
	public static final long KeyOid = 0x200000000L;

	@JSProperty
	public static final long IsKey = 0x00L;

	@JSProperty
	public static final long IsRecord = 0x40L;

	@JSProperty
	public static final long MaskRecord = 0x40L;

	/**
	 *	Does this Oid indicate a Record value? Record values are essential to the operation of the code.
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
	 *	Does this Oid indicate a Key value?  Any value which isn't the primary key or the record itself must be key, whether unique or duplicates allowed to be determined.
	 *
	 *	@param value
	 *
	 *	@return True if the Oid indicates a Key value, otherwise false.
	 */
	@JSExport
	public static boolean isKey(long value) {
		return((value & MaskRecord) == IsKey);
	}

	@JSProperty
	public static final long HistoricalOid = 0x300000000L;

	@JSProperty
	public static final long CurrentOid = 0x400000000L;

	@JSProperty
	public static final long IsCurrent = 0x00L;

	@JSProperty
	public static final long IsHistorical = 0x80L;

	@JSProperty
	public static final long MaskHistorical = 0x80L;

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
		return((value & MaskHistorical) == IsCurrent);
	}

	@JSProperty
	public static final long SentOid = 0x500000000L;

	@JSProperty
	public static final long ReceivedOid = 0x600000000L;

	@JSProperty
	public static final long IsSentObject = 0x100L;

	@JSProperty
	public static final long IsReceivedObject = 0x00L;

	@JSProperty
	public static final long MaskSentObject = 0x100L;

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
		return((value & MaskSentObject) == IsReceivedObject);
	}

	@JSProperty
	public static final long VisibleOid = 0x700000000L;

	@JSProperty
	public static final long InvisibleOid = 0x800000000L;

	@JSProperty
	public static final long IsVisible = 0x200L;

	@JSProperty
	public static final long IsInvisible = 0x000L;

	@JSProperty
	public static final long MaskVisible = 0x200L;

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
		return((value & MaskVisible) == IsInvisible);
	}

	@JSProperty
	public static final long InstanceOid = 0x900000000L;

	@JSProperty
	public static final long ArrayOid = 0xa00000000L;

	@JSProperty
	public static final long IsInstance = 0x400L;

	@JSProperty
	public static final long IsArray = 0x000L;

	@JSProperty
	public static final long MaskInstance = 0x400L;

	@JSProperty
	public static final long ReservedFlag = 0x800L;

	@JSProperty
	public static final long ReservedOid1ForFlag = 0xb00000000L;

	@JSProperty
	public static final long ReservedOid2ForFlag = 0xc00000000L;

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
		return((value & MaskInstance) == IsArray);
	}

	@JSProperty
	public final static long FlagMask		= 0x0000000000000fffL;

	@JSProperty
	public final static long SchemaIdMask	= 0x7fff000000000000L;

	@JSProperty
	public final static long IndexMask		= 0x000000003ffff000L;

	@JSProperty
	public final static long OidMask		= 0x0000ffffc000ffffL;

	@JSProperty
	public final static long MtReferenceBaseOid = 0x400000000L;

	@JSProperty
	public final static long MtReferenceBaseArrayOid = MtReferenceBaseOid | IsArray;

	@JSProperty
	public final static long MtReferenceBaseVArrayOid = MtReferenceBaseOid | IsArray | IsVirtual;

	@JSProperty
	public final static long AnyObjOid = 0x800000000L;

	@JSProperty
	public final static long AnyObjArrayOid = AnyObjOid | IsArray;

	@JSProperty
	public final static long AnyObjVArrayOid = AnyObjOid | IsArray | IsVirtual;

	@JSProperty
	public final static long LibEntryOid = 0xc00000000L;

	@JSProperty
	public final static long LibEntryArrayOid = LibEntryOid | IsArray;

	@JSProperty
	public final static long LibEntryVArrayOid = LibEntryOid | IsArray | IsVirtual;

	@JSProperty
	public final static long BlobOid = 0x1000000000L;

	@JSProperty
	public final static long BlobArrayOid = BlobOid | IsArray;

	@JSProperty
	public final static long BlobVArrayOid = BlobOid | IsArray | IsVirtual;

	@JSProperty
	public final static long BooleanOid = 0x1400000000L;

	@JSProperty
	public final static long BooleanArrayOid = BooleanOid | IsArray;

	@JSProperty
	public final static long BooleanVArrayOid = BooleanOid | IsArray | IsVirtual;

	@JSProperty
	public final static long CharOid = 0x1800000000L;

	@JSProperty
	public final static long CharArrayOid = CharOid | IsArray;

	@JSProperty
	public final static long CharVArrayOid = CharOid | IsArray | IsVirtual;

	@JSProperty
	public final static long Utf8CharOid = 0x1c00000000L;

	@JSProperty
	public final static long Utf8CharArrayOid = Utf8CharOid | IsArray;

	@JSProperty
	public final static long Utf8CharVArrayOid = Utf8CharOid | IsArray | IsVirtual;

	@JSProperty
	public final static long Utf16CharOid = 0x2000000000L;

	@JSProperty
	public final static long Utf16CharArrayOid = Utf16CharOid | IsArray;

	@JSProperty
	public final static long Utf16CharVArrayOid = Utf16CharOid | IsArray | IsVirtual;

	@JSProperty
	public final static long Utf32CharOid = 0x2400000000L;

	@JSProperty
	public final static long Utf32CharArrayOid = Utf32CharOid | IsArray;

	@JSProperty
	public final static long Utf32CharVArrayOid = Utf32CharOid | IsArray | IsVirtual;

	@JSProperty
	public final static long Int8Oid = 0x2800000000L;

	@JSProperty
	public final static long Int8ArrayOid = Int8Oid | IsArray;

	@JSProperty
	public final static long Int8VArrayOid = Int8Oid | IsArray | IsVirtual;

	@JSProperty
	public final static long Int16Oid = 0x2c00000000L;

	@JSProperty
	public final static long Int16ArrayOid = Int16Oid | IsArray;

	@JSProperty
	public final static long Int16VArrayOid = Int16Oid | IsArray | IsVirtual;

	@JSProperty
	public final static long Int32Oid = 0x3000000000L;

	@JSProperty
	public final static long Int32ArrayOid = Int32Oid | IsArray;

	@JSProperty
	public final static long Int32VArrayOid = Int32Oid | IsArray | IsVirtual;

	@JSProperty
	public final static long Int64Oid = 0x3400000000L;

	@JSProperty
	public final static long Int64ArrayOid = Int64Oid | IsArray;

	@JSProperty
	public final static long Int64VArrayOid = Int64Oid | IsArray | IsVirtual;

	@JSProperty
	public final static long ByteOid = 0x3800000000L;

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
	public final static long FloatOid = 0x3c00000000L;

	@JSProperty
	public final static long FloatArrayOid = FloatOid | IsArray;

	@JSProperty
	public final static long FloatVArrayOid = FloatOid | IsArray | IsVirtual;

	@JSProperty
	public final static long DoubleOid = 0x4000000000L;

	@JSProperty
	public final static long DoubleArrayOid = DoubleOid | IsArray;

	@JSProperty
	public final static long DoubleVArrayOid = DoubleOid | IsArray | IsVirtual;

	@JSProperty
	public final static long NumberOid = 0x4400000000L;

	@JSProperty
	public final static long NumberArrayOid = NumberOid | IsArray;

	@JSProperty
	public final static long NumberVArrayOid = NumberOid | IsArray | IsVirtual;

	@JSProperty
	public final static long NmTokenOid = 0x4800000000L;

	@JSProperty
	public final static long NmTokenArrayOid = NmTokenOid | IsArray;

	@JSProperty
	public final static long NmTokenVArrayOid = NmTokenOid | IsArray | IsVirtual;

	@JSProperty
	public final static long NmTokensOid = 0x4c00000000L;

	@JSProperty
	public final static long NmTokensArrayOid = NmTokensOid | IsArray;

	@JSProperty
	public final static long NmTokensVArrayOid = NmTokensOid | IsArray | IsVirtual;

	@JSProperty
	public final static long LocalDateOid = 0x5000000000L;

	@JSProperty
	public final static long LocalDateArrayOid = LocalDateOid | IsArray;

	@JSProperty
	public final static long LocalDateVArrayOid = LocalDateOid | IsArray | IsVirtual;

	@JSProperty
	public final static long LocalTimeOid = 0x5400000000L;

	@JSProperty
	public final static long LocalTimeArrayOid = LocalTimeOid | IsArray;

	@JSProperty
	public final static long LocalTimeVArrayOid = LocalTimeOid | IsArray | IsVirtual;

	@JSProperty
	public final static long LocalDateTimeOid = 0x5800000000L;

	@JSProperty
	public final static long LocalDateTimeArrayOid = LocalDateTimeOid | IsArray;

	@JSProperty
	public final static long LocalDateTimeVArrayOid = LocalDateTimeOid | IsArray | IsVirtual;

	@JSProperty
	public final static long TzDateOid = 0x5c00000000L;

	@JSProperty
	public final static long TzDateArrayOid = TzDateOid | IsArray;

	@JSProperty
	public final static long TzDateVArrayOid = TzDateOid | IsArray | IsVirtual;

	@JSProperty
	public final static long TzDateTimeOid = 0x6000000000L;

	@JSProperty
	public final static long TzDateTimeArrayOid = TzDateTimeOid | IsArray;

	@JSProperty
	public final static long TzDateTimeVArrayOid = TzDateTimeOid | IsArray | IsVirtual;

	@JSProperty
	public final static long TzTimeOid = 0x6400000000L;

	@JSProperty
	public final static long TzTimeArrayOid = TzTimeOid | IsArray;

	@JSProperty
	public final static long TzTimeVArrayOid = TzTimeOid | IsArray | IsVirtual;

	@JSProperty
	public final static long StringOid = 0x6800000000L;

	@JSProperty
	public final static long StringArrayOid = StringOid | IsArray;

	@JSProperty
	public final static long StringVArrayOid = StringOid | IsArray | IsVirtual;

	@JSProperty
	public final static long TokenOid = 0x6c00000000L;

	@JSProperty
	public final static long TokenArrayOid = TokenOid | IsArray;

	@JSProperty
	public final static long TokenVArrayOid = TokenOid | IsArray | IsVirtual;

	@JSProperty
	public final static long TokensOid = 0x7000000000L;

	@JSProperty
	public final static long TokensArrayOid = TokensOid | IsArray;

	@JSProperty
	public final static long TokensVArrayOid = TokensOid | IsArray | IsVirtual;

	@JSProperty
	public final static long Md5KeyHashOid = 0x7400000000L;

	@JSProperty
	public final static long Md5KeyHashArrayOid = Md5KeyHashOid | IsArray;

	@JSProperty
	public final static long Md5KeyHashVArrayOid = Md5KeyHashOid | IsArray | IsVirtual;

	@JSProperty
	public final static long Sha224KeyHashOid = 0x7800000000L;

	@JSProperty
	public final static long Sha224KeyHashArrayOid = Sha224KeyHashOid | IsArray;

	@JSProperty
	public final static long Sha224KeyHashVArrayOid = Sha224KeyHashOid | IsArray | IsVirtual;

	@JSProperty
	public final static long Sha256KeyHashOid = 0x7c00000000L;

	@JSProperty
	public final static long Sha256KeyHashArrayOid = Sha256KeyHashOid | IsArray;

	@JSProperty
	public final static long Sha256KeyHashVArrayOid = Sha256KeyHashOid | IsArray | IsVirtual;

	@JSProperty
	public final static long Sha384KeyHashOid = 0x8000000000L;

	@JSProperty
	public final static long Sha384KeyHashArrayOid = Sha384KeyHashOid | IsArray;

	@JSProperty
	public final static long Sha384KeyHashVArrayOid = Sha384KeyHashOid | IsArray | IsVirtual;

	@JSProperty
	public final static long Sha512KeyHashOid = 0x8400000000L;

	@JSProperty
	public final static long Sha512KeyHashArrayOid = Sha512KeyHashOid | IsArray;

	@JSProperty
	public final static long Sha512KeyHashVArrayOid = Sha512KeyHashOid | IsArray | IsVirtual;

	@JSProperty
	public final static long Sha3224KeyHashOid = 0x8800000000L;

	@JSProperty
	public final static long Sha3224KeyHashArrayOid = Sha3224KeyHashOid | IsArray;

	@JSProperty
	public final static long Sha3224KeyHashVArrayOid = Sha3224KeyHashOid | IsArray | IsVirtual;

	@JSProperty
	public final static long Sha3256KeyHashOid = 0x8c00000000L;

	@JSProperty
	public final static long Sha3256KeyHashArrayOid = Sha3256KeyHashOid | IsArray;

	@JSProperty
	public final static long Sha3256KeyHashVArrayOid = Sha3256KeyHashOid | IsArray | IsVirtual;

	@JSProperty
	public final static long Sha3384KeyHashOid = 0x9000000000L;

	@JSProperty
	public final static long Sha3384KeyHashArrayOid = Sha3384KeyHashOid | IsArray;

	@JSProperty
	public final static long Sha3384KeyHashVArrayOid = Sha3384KeyHashOid | IsArray | IsVirtual;

	@JSProperty
	public final static long Sha3512KeyHashOid = 0x9400000000L;

	@JSProperty
	public final static long Sha3512KeyHashArrayOid = Sha3512KeyHashOid | IsArray;

	@JSProperty
	public final static long Sha3512KeyHashVArrayOid = Sha3512KeyHashOid | IsArray | IsVirtual;

	@JSProperty
	public final static long EnumOid = 0x9800000000L;

	@JSProperty
	public final static long EnumArrayOid = EnumOid | IsArray;

	@JSProperty
	public final static long EnumVArrayOid = EnumOid | IsArray | IsVirtual;

	@JSProperty
	public final static long Id8Oid = 0x9c00000000L;

	@JSProperty
	public final static long Id8ArrayOid = Id8Oid | IsArray;

	@JSProperty
	public final static long Id8VArrayOid = Id8Oid | IsArray | IsVirtual;

	@JSProperty
	public final static long Id16Oid = 0xa000000000L;

	@JSProperty
	public final static long Id16ArrayOid = Id16Oid | IsArray;

	@JSProperty
	public final static long Id16VArrayOid = Id16Oid | IsArray | IsVirtual;

	@JSProperty
	public final static long Id32Oid = 0xa400000000L;

	@JSProperty
	public final static long Id32ArrayOid = Id32Oid | IsArray;

	@JSProperty
	public final static long Id32VArrayOid = Id32Oid | IsArray | IsVirtual;

	@JSProperty
	public final static long Id64Oid = 0xa800000000L;

	@JSProperty
	public final static long Id64ArrayOid = Id64Oid | IsArray;

	@JSProperty
	public final static long Id64VArrayOid = Id64Oid | IsArray | IsVirtual;

	@JSProperty
	public final static long UInt8Oid = 0xac00000000L;

	@JSProperty
	public final static long UInt8ArrayOid = UInt8Oid | IsArray;

	@JSProperty
	public final static long UInt8VArrayOid = UInt8Oid | IsArray | IsVirtual;

	@JSProperty
	public final static long UInt16Oid = 0xb000000000L;

	@JSProperty
	public final static long UInt16ArrayOid = UInt16Oid | IsArray;

	@JSProperty
	public final static long UInt16VArrayOid = UInt16Oid | IsArray | IsVirtual;

	@JSProperty
	public final static long UInt32Oid = 0xb400000000L;

	@JSProperty
	public final static long UInt32ArrayOid = UInt32Oid | IsArray;

	@JSProperty
	public final static long UInt32VArrayOid = UInt32Oid | IsArray | IsVirtual;

	@JSProperty
	public final static long UInt64Oid = 0xb800000000L;

	@JSProperty
	public final static long UInt64ArrayOid = UInt64Oid | IsArray;

	@JSProperty
	public final static long UInt64VArrayOid = UInt64Oid | IsArray | IsVirtual;

	@JSProperty
	public final static long UuidOid = 0xbc00000000L;

	@JSProperty
	public final static long UuidArrayOid = UuidOid | IsArray;

	@JSProperty
	public final static long UuidVArrayOid = UuidOid | IsArray | IsVirtual;

	@JSProperty
	public final static long Uuid6Oid = 0xc000000000L;

	@JSProperty
	public final static long Uuid6ArrayOid = Uuid6Oid | IsArray;

	@JSProperty
	public final static long Uuid6VArrayOid = Uuid6Oid | IsArray | IsVirtual;

	@JSProperty
	public final static long ArgumentExceptionOid = 0xc400000000L;

	@JSProperty
	public final static long ArgumentOverflowExceptionOid = 0xc800000000L;

	@JSProperty
	public final static long ArgumentRangeExceptionOid = 0xcc00000000L;

	@JSProperty
	public final static long ArgumentUnderflowExceptionOid = 0xd000000000L;

	@JSProperty
	public final static long BigDecimalUtilOid = 0xd400000000L;

	@JSProperty
	public final static long CachedMessageLogOid = 0xd800000000L;

	@JSProperty
	public final static long CannotDeleteNewInstanceExceptionOid = 0xdc00000000L;

	@JSProperty
	public final static long CannotMoveEditedObjectExceptionOid = 0xe000000000L;

	@JSProperty
	public final static long CollisionDetectedExceptionOid = 0xe400000000L;

	@JSProperty
	public final static long ConsoleMessageLogOid = 0xe800000000L;

	@JSProperty
	public final static long DataNotFoundExceptionOid = 0xec00000000L; 

	@JSProperty
	public final static long DbExceptionOid = 0xf000000000L;

	@JSProperty
	public final static long DbUtilOid = 0xf400000000L;

	@JSProperty
	public final static long DependentsDetectedExceptionOid = 0xf800000000L;

	@JSProperty
	public final static long EditAlreadyOpenExceptionOid = 0xfc00000000L;

	@JSProperty
	public final static long EmptyArgumentExceptionOid = 0x10000000000L;

	@JSProperty
	public final static long FireOnInstanceOfOid = 0x10400000000L;

	@JSProperty
	public final static long FiringListOid = 0x10800000000L;

	@JSProperty
	public final static long HostAddrOid = 0x10c00000000L;

	@JSProperty
	public final static long InvalidArgumentExceptionOid = 0x11000000000L;

	@JSProperty
	public final static long InvalidStateExceptionOid = 0x11400000000L;

	@JSProperty
	public final static long KeyHashBaseOid = 0x11800000000L;

	@JSProperty
	public final static long MessageLogOid = 0x11c00000000L;

	@JSProperty
	public final static long MtBooleanOid = 0x12000000000L;

	@JSProperty
	public final static long MtBooleanArrayOid = MtBooleanOid | IsArray;

	@JSProperty
	public final static long MtBooleanVArrayOid = MtBooleanOid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtByteOid = 0x12400000000L;

	@JSProperty
	public final static long MtByteArrayOid = MtByteOid | IsArray;

	@JSProperty
	public final static long MtByteVArrayOid = MtByteOid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtConfidence16Oid = 0x12800000000L;

	@JSProperty
	public final static long MtConfidence16ArrayOid = MtConfidence16Oid | IsArray;

	@JSProperty
	public final static long MtConfidence16VArrayOid = MtConfidence16Oid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtConfidence32Oid = 0x12c00000000L;

	@JSProperty
	public final static long MtConfidence32ArrayOid = MtConfidence32Oid | IsArray;

	@JSProperty
	public final static long MtConfidence32VArrayOid = MtConfidence32Oid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtConfidence64Oid = 0x13000000000L;

	@JSProperty
	public final static long MtConfidence64ArrayOid = MtConfidence64Oid | IsArray;

	@JSProperty
	public final static long MtConfidence64VArrayOid = MtConfidence64Oid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtConfidence8Oid = 0x13400000000L;

	@JSProperty
	public final static long MtConfidence8ArrayOid = MtConfidence8Oid | IsArray;

	@JSProperty
	public final static long MtConfidence8VArrayOid = MtConfidence8Oid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtDoubleOid = 0x13800000000L;

	@JSProperty
	public final static long MtDoubleArrayOid = MtDoubleOid | IsArray;

	@JSProperty
	public final static long MtDoubleVArrayOid = MtDoubleOid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtFloatOid = 0x13c00000000L;

	@JSProperty
	public final static long MtFloatArrayOid = MtFloatOid | IsArray;

	@JSProperty
	public final static long MtFloatVArrayOid = MtFloatOid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtHostAddrOid = 0x4f0000L;

	@JSProperty
	public final static long MtHostAddrArrayOid = MtHostAddrOid | IsArray;

	@JSProperty
	public final static long MtHostAddrVArrayOid = MtHostAddrOid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtInt16Oid = 0x500000L;

	@JSProperty
	public final static long MtInt16ArrayOid = MtInt16Oid | IsArray;

	@JSProperty
	public final static long MtInt16VArrayOid = MtInt16Oid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtInt32Oid = 0x510000L;

	@JSProperty
	public final static long MtInt32ArrayOid = MtInt32Oid | IsArray;

	@JSProperty
	public final static long MtInt32VArrayOid = MtInt32Oid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtInt64Oid = 0x520000L;

	@JSProperty
	public final static long MtInt64ArrayOid =MtInt64Oid | IsArray; 

	@JSProperty
	public final static long MtInt64VArrayOid = MtInt64Oid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtInt8Oid = 0x530000L;

	@JSProperty
	public final static long MtInt8ArrayOid =  MtInt8Oid | IsArray;

	@JSProperty
	public final static long MtInt8VArrayOid = MtInt8Oid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtLocalDateOid = 0x540000L;

	@JSProperty
	public final static long MtLocalDateArrayOid = MtLocalDateOid | IsArray;

	@JSProperty
	public final static long MtLocalDateVArrayOid = MtLocalDateOid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtLocalTimeOid = 0x550000L;

	@JSProperty
	public final static long MtLocalTimeArrayOid = MtLocalTimeOid | IsArray;

	@JSProperty
	public final static long MtLocalTimeVArrayOid = MtLocalTimeOid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtLocalDateTimeOid = 0x560000L;

	@JSProperty
	public final static long MtLocalDateTimeArrayOid = MtLocalDateTimeOid | IsArray;

	@JSProperty
	public final static long MtLocalDateTimeVArrayOid = MtLocalDateTimeOid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtTzDateOid = 0x570000L;

	@JSProperty
	public final static long MtTzDateArrayOid = MtTzDateOid | IsArray;

	@JSProperty
	public final static long MtTzDateVArrayOid = MtTzDateOid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtTzTimeOid = 0x580000L;

	@JSProperty
	public final static long MtTzTimeArrayOid = MtTzTimeOid | IsArray;

	@JSProperty
	public final static long MtTzTimeVArrayOid = MtTzTimeOid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtTzTimestampOid = 0x590000L;

	@JSProperty
	public final static long MtTzTimestampArrayOid = MtTzTimestampOid | IsArray;

	@JSProperty
	public final static long MtTzTimestampVArrayOid = MtTzTimestampOid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtMd5KeyHashOid = 0x5a0000L;

	@JSProperty
	public final static long MtMd5KeyHashArrayOid = MtMd5KeyHashOid | IsArray;

	@JSProperty
	public final static long MtMd5KeyHashVArrayOid = MtMd5KeyHashOid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtNmTokenOid = 0x5b0000L;

	@JSProperty
	public final static long MtNmTokenArrayOid = MtNmTokenOid | IsArray;

	@JSProperty
	public final static long MtNmTokenVArrayOid = MtNmTokenOid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtNmTokensOid = 0x5c0000L;

	@JSProperty
	public final static long MtNmTokensArrayOid = MtNmTokensOid | IsArray;

	@JSProperty
	public final static long MtNmTokensVArrayOid = MtNmTokensOid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtReferenceOid = 0x5d0000L;

	@JSProperty
	public final static long MtReferenceArrayOid = MtReferenceOid | IsArray;

	@JSProperty
	public final static long MtReferenceVArrayOid = MtReferenceOid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtResourceOid = 0x5e0000L;

	@JSProperty
	public final static long MtResourceArrayOid = MtResourceOid | IsArray;

	@JSProperty
	public final static long MtResourceVArrayOid = MtResourceOid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtResourceBundleOid = 0x5f0000L;

	@JSProperty
	public final static long MtResourceBundleArrayOid = MtResourceBundleOid | IsArray;

	@JSProperty
	public final static long MtResourceBundleVArrayOid = MtResourceBundleOid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtSha224KeyHashOid = 0x600000L;

	@JSProperty
	public final static long MtSha224KeyHashArrayOid = MtSha224KeyHashOid | IsArray;

	@JSProperty
	public final static long MtSha224KeyHashVArrayOid = MtSha224KeyHashOid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtSha256KeyHashOid = 0x610000L;

	@JSProperty
	public final static long MtSha256KeyHashArrayOid = MtSha256KeyHashOid | IsArray;

	@JSProperty
	public final static long MtSha256KeyHashVArrayOid = MtSha256KeyHashOid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtSha384KeyHashOid = 0x620000L;

	@JSProperty
	public final static long MtSha384KeyHashArrayOid = MtSha384KeyHashOid | IsArray;

	@JSProperty
	public final static long MtSha384KeyHashVArrayOid = MtSha384KeyHashOid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtSha512KeyHashOid = 0x630000L;

	@JSProperty
	public final static long MtSha512KeyHashArrayOid = MtSha512KeyHashOid | IsArray;

	@JSProperty
	public final static long MtSha512KeyHashVArrayOid = MtSha512KeyHashOid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtSha3224KeyHashOid = 0x640000L;

	@JSProperty
	public final static long MtSha3224KeyHashArrayOid = MtSha3224KeyHashOid | IsArray;

	@JSProperty
	public final static long MtSha3224KeyHashVArrayOid = MtSha3224KeyHashOid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtSha3256KeyHashOid = 0x650000L;

	@JSProperty
	public final static long MtSha3256KeyHashArrayOid = MtSha3256KeyHashOid | IsArray;

	@JSProperty
	public final static long MtSha3256KeyHashVArrayOid = MtSha3256KeyHashOid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtSha3384KeyHashOid = 0x660000L;

	@JSProperty
	public final static long MtSha3384KeyHashArrayOid = MtSha3384KeyHashOid | IsArray;

	@JSProperty
	public final static long MtSha3384KeyHashVArrayOid = MtSha3384KeyHashOid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtSha3512KeyHashOid = 0x670000L;

	@JSProperty
	public final static long MtSha3512KeyHashArrayOid = MtSha3512KeyHashOid | IsArray;

	@JSProperty
	public final static long MtSha3512KeyHashVArrayOid = MtSha3512KeyHashOid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtStringOid = 0x680000L;

	@JSProperty
	public final static long MtStringArrayOid = MtStringOid | IsArray;

	@JSProperty
	public final static long MtStringVArrayOid = MtStringOid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtTokenOid = 0x690000L;

	@JSProperty
	public final static long MtTokenArrayOid = MtTokenOid | IsArray;

	@JSProperty
	public final static long MtTokenVArrayOid = MtTokenOid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtTokensOid = 0x6a0000L;

	@JSProperty
	public final static long MtTokensArrayOid = MtTokensOid | IsArray;

	@JSProperty
	public final static long MtTokensVArrayOid = MtTokensOid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtTriStateOid = 0x6b0000L;

	@JSProperty
	public final static long MtTriStateArrayOid = MtTriStateOid | IsArray;

	@JSProperty
	public final static long MtTriStateVArrayOid = MtTriStateOid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtUInt16Oid = 0x6c0000L;

	@JSProperty
	public final static long MtUInt16ArrayOid = MtUInt16Oid | IsArray;

	@JSProperty
	public final static long MtUInt16VArrayOid = MtUInt16Oid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtUInt32Oid = 0x6d0000L;

	@JSProperty
	public final static long MtUInt32ArrayOid = MtUInt32Oid | IsArray;

	@JSProperty
	public final static long MtUInt32VArrayOid = MtUInt32Oid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtUInt64Oid = 0x6e0000L;

	@JSProperty
	public final static long MtUInt64ArrayOid = MtUInt64Oid | IsArray;

	@JSProperty
	public final static long MtUInt64VArrayOid = MtUInt64Oid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtUInt8Oid = 0x6f0000L;

	@JSProperty
	public final static long MtUInt8ArrayOid = MtUInt8Oid | IsArray;

	@JSProperty
	public final static long MtUInt8VArrayOid = MtUInt8Oid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtUrlOid = 0x700000L;

	@JSProperty
	public final static long MtUrlArrayOid = MtUrlOid | IsArray;

	@JSProperty
	public final static long MtUrlVArrayOid = MtUrlOid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtUtf8StringOid = 0x710000L;

	@JSProperty
	public final static long MtUtf8StringArrayOid = MtUtf8StringOid | IsArray;

	@JSProperty
	public final static long MtUtf8StringVArrayOid = MtUtf8StringOid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtUtf16StringOid = 0x720000L;

	@JSProperty
	public final static long MtUtf16StringArrayOid = MtUtf16StringOid | IsArray;

	@JSProperty
	public final static long MtUtf16StringVArrayOid = MtUtf16StringOid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtUtf32StringOid = 0x730000L;

	@JSProperty
	public final static long MtUtf32StringArrayOid = MtUtf32StringOid | IsArray;

	@JSProperty
	public final static long MtUtf32StringVArrayOid = MtUtf32StringOid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtUuidOid = 0x740000L;

	@JSProperty
	public final static long MtUuidArrayOid = MtUuidOid | IsArray;

	@JSProperty
	public final static long MtUuidVArrayOid = MtUuidOid | IsArray | IsVirtual;

	@JSProperty
	public final static long MtUuid6Oid = 0x750000L;

	@JSProperty
	public final static long MtUuid6ArrayOid = MtUuid6Oid | IsArray;

	@JSProperty
	public final static long MtUuid6VArrayOid = MtUuid6Oid | IsArray | IsVirtual;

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
