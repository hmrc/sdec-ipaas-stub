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

package uk.gov.hmrc.sdecipaasstub.dto

import play.api.libs.json.*

import java.time.LocalDate
import scala.util.Try

case class RequestedBy(day: Int, month: Int, year: Int) {
  def asLocalDate: LocalDate = LocalDate.of(year, month, day)
}

object RequestedBy {
  given format: OFormat[RequestedBy] = Json.format[RequestedBy]
}

enum ThreadResolved {
  case RESOLVED
}

object ThreadResolved {
  given Format[ThreadResolved] = Format(
    Reads {
      case JsString(str) =>
        Try(ThreadResolved.valueOf(str))
          .map(JsSuccess(_))
          .getOrElse(JsError(s"Invalid thread status: $str, can only update thread to status RESOLVED"))
      case _ => JsError(s"Invalid thread status. Expected status RESOLVED or no status")
    },
    Writes(status => JsString(status.toString))
  )
}

final case class ThreadUpdate(
                               firstName: Option[String],
                               surname: Option[String],
                               email: Option[String],
                               mobile: Option[String],
                               nino: Option[String],
                               caseReference: Option[String],
                               threadStatus: ThreadResolved,
                               requestedItems: List[String],
                               message: String,
                               requestedBy: RequestedBy
                             )

object ThreadUpdate {
  given format: OFormat[ThreadUpdate] = Json.format[ThreadUpdate]

  def fromJson(json: JsValue): JsResult[ThreadUpdate] = json.validate[ThreadUpdate]
}
