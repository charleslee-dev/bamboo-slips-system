import request from "@/utils/request";

export function downloadFile(file) {
  let link = document.createElement('a');
  link.style.display = 'none';
  link.href = process.env.VUE_APP_BASE_API + file
  document.body.appendChild(link);
  link.click();
}

export function downloadFileByName(fileName) {
  return request({
    url: '/common/download/resource?resource=' + fileName,
    method: 'get'
  })
}
