/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.sdecipaasstub.mappings

import play.api.mvc.Results.*
import uk.gov.hmrc.sdecipaasstub.mappings.Identifier.*

enum StubId(val `type`: Identifier) {

  case ABC12345123412 extends StubId(`type` = ThreadReference)
  case DEF12345123412 extends StubId(`type` = ThreadReference)
  case KEF12345123412 extends StubId(`type` = ThreadReference)
  case VEF12345123412 extends StubId(`type` = ThreadReference)
  case KL897865432211 extends StubId(`type` = ThreadReference)
  case TR988788688588 extends StubId(`type` = ThreadReference)

  case ERROR0000500 extends StubId(`type` = ThreadReference)
  case WM111111D extends StubId(`type` = Nino)
  case THREADSTUB0001 extends StubId(`type` = Pid)
  case DEF456 extends StubId(`type` = Pid)
  case GHI789 extends StubId(`type` = Pid)

  // Create Thread Reference Number : SDEC-1493
  case STR012 extends StubId(`type` = Pid)
  case STR013 extends StubId(`type` = Pid)
  case STR014 extends StubId(`type` = Pid)
  case STR015 extends StubId(`type` = Pid)
  case STR016 extends StubId(`type` = Pid)
  case MLL012 extends StubId(`type` = Pid)
  case MLL013 extends StubId(`type` = Pid)
  case MLL014 extends StubId(`type` = Pid)
  case MLL015 extends StubId(`type` = Pid)

  case Test extends StubId(`type` = TestOnly)
  case MissingFileTestOnly extends StubId(`type` = TestOnly)
  case MissingJsonTestOnly extends StubId(`type` = TestOnly)
  case THREADSTUB0002 extends StubId(`type` = Pid)
}

enum Stub(val id: StubId, val description: String, val responsePath: Option[String], val resultStatus: Status) {

  case MissingJsonTestOnlyStub
      extends Stub(
        StubId.MissingJsonTestOnly,
        "Stub to be used in StubMappingServiceSpec only",
        Some("responses/testOnlyInvalidContent.json"),
        Ok
      )

  case TestOnlyStub
      extends Stub(StubId.Test, "Stub to be used in StubMappingServiceSpec only", Some("responses/testOnly.json"), Ok)

  case MissingFileTestOnlyStub
      extends Stub(
        StubId.MissingFileTestOnly,
        "Stub to be used in StubMappingServiceSpec only",
        Some("responses/missing.json"),
        Ok
      )

  case CreateThreadSuccess1
      extends Stub(
        StubId.STR012,
        "Stub that returns a thread creation success response",
        Some("responses/createThreadSuccess1.json"),
        Ok
      )

  case CreateThreadSuccess2
      extends Stub(
        StubId.STR013,
        "Stub that returns a thread creation success response",
        Some("responses/createThreadSuccess2.json"),
        Ok
      )

  case CreateInvalidThread1
      extends Stub(
        StubId.STR014,
        "Stub that returns a thread creation success response",
        Some("responses/createInvalidThread1.json"),
        Ok
      )

  case CreateInvalidThread2
      extends Stub(
        StubId.STR015,
        "Stub that returns a thread creation success response",
        Some("responses/createInvalidThread2.json"),
        Ok
      )

  case CreateThreadIncorrectResponseCode
      extends Stub(
        StubId.STR016,
        "Stub that returns a thread creation success response",
        None,
        new Status(204)
      )

  case CreateThreadFailure500
      extends Stub(
        StubId.MLL012,
        "Stub that returns a failure for creating a thread",
        Some("responses/internalServerError.json"),
        InternalServerError
      )

  case CreateThreadFailure503
      extends Stub(
        StubId.MLL013,
        "Stub that returns a failure for creating a thread",
        Some("responses/serviceUnavailableError.json"),
        ServiceUnavailable
      )

  case CreateThreadFailure502
      extends Stub(
        StubId.MLL014,
        "Stub that returns a failure for creating a thread",
        Some("responses/serviceUnavailableError.json"),
        BadGateway
      )

  case CreateThreadFailure504
      extends Stub(
        StubId.MLL015,
        "Stub that returns a failure for creating a thread",
        Some("responses/serviceUnavailableError.json"),
        GatewayTimeout
      )

  case UpdateThreadSuccess
      extends Stub(
        StubId.DEF12345123412,
        "Stub that returns a thread update success response",
        Some("responses/updateThreadSuccess.json"),
        Ok
      )

  case UpdateThread400
      extends Stub(
        StubId.KEF12345123412,
        "Stub that returns a 400 for update thread request",
        Some("responses/updateThreadReturns400.json"),
        BadRequest
      )

  case UpdateThread500
      extends Stub(
        StubId.VEF12345123412,
        "Stub that returns a 500 for update thread request",
        Some("responses/updateThreadReturns500.json"),
        InternalServerError
      )

  case GetThreadSuccess
      extends Stub(
        StubId.ABC12345123412,
        "Stub that returns thread details",
        Some("responses/getThreadSuccess.json"),
        Ok
      )
  case GetThreadServerError
      extends Stub(
        StubId.ERROR0000500,
        "Stub that returns an internal server error",
        Some("responses/internalServerError.json"),
        InternalServerError
      )
  case GetThreadSummarySuccess
      extends Stub(
        StubId.THREADSTUB0001,
        "Stub that returns thread summary",
        Some("responses/getThreadSummarySuccess.json"),
        Ok
      )
  case StaffUpdateSuccess
      extends Stub(
        StubId.DEF456,
        "Stub that returns staff update success",
        Some("responses/staffUpdateSuccess.json"),
        Ok
      )
  case StaffInsertSuccess
      extends Stub(
        StubId.GHI789,
        "Stub that returns staff insert success",
        Some("responses/staffInsertSuccess.json"),
        Ok
      )
  case TextFileSaveSuccess
      extends Stub(
        StubId.KL897865432211,
        "Stub that returns file insert success response",
        Some("responses/saveTextFileSuccess.json"),
        Created
      )
  case PdfFileSaveSuccess
      extends Stub(
        StubId.TR988788688588,
        "Stub that returns file insert success response",
        Some("responses/savePdfFileSuccess.json"),
        Created
      )
  case GetThreadSummaryEmpty
      extends Stub(
        StubId.THREADSTUB0002,
        "Stub that returns an empty thread summary list",
        Some("responses/getThreadSummaryEmpty.json"),
        Ok
      )

}
